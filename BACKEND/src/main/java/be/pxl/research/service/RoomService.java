package be.pxl.research.service;

import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.KitchenOrderDTO;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.api.response.OrderDetailsDTO;
import be.pxl.research.domain.FamilyOrder;
import be.pxl.research.domain.KitchenOrder;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.KitchenOrderRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class RoomService {



    private static final String ORDER_NOT_FOUND = "Bestelling niet gevonden"; // Defined constant
    private static final String ORDER_ALREADY_SENT = "Bestelling is al verstuurd naar de keuken"; // New constant
    private static final String STATUS_SENT_TO_KITCHEN = "Verstuurd naar keuken"; // New constant

    private final OrderRepository orderRepository;
    private final KitchenOrderRepository kitchenOrderRepository;
    private final OrderDishHelper orderDishHelper;
    private final OrderDishesRepository orderDishesRepository;

    public RoomService(OrderRepository orderRepository, KitchenOrderRepository kitchenOrderRepository,
            OrderDishHelper orderDishHelper, OrderDishesRepository orderDishesRepository) {
        this.orderRepository = orderRepository;
        this.kitchenOrderRepository = kitchenOrderRepository;
        this.orderDishHelper = orderDishHelper;
        this.orderDishesRepository = orderDishesRepository;
    }

    public OrderDetailsDTO getOrder(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new DishException(ORDER_NOT_FOUND));

        return createNewOrderDetailsDTO(order);
    }

    public List<OrderDTO> getOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(order -> new OrderDTO(order.getId(), order.getFamily().getFamilyName(),
                order.getTotalCost(), order.getAmountPaid())).toList();
    }

    public List<OrderDetailsDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::createNewOrderDetailsDTO)
                .toList();
    }

    public OrderDetailsDTO updateOrder(UUID familyId, UpdateOrderRequest updateOrderRequest) {
        Order order = orderRepository.findByFamilyId(familyId);

        if (order == null) {
            throw new DishException(ORDER_NOT_FOUND);
        }

        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        orderRepository.save(order);
        order = orderRepository.findByFamilyId(familyId);
        return createNewOrderDetailsDTO(order);
    }

    public OrderDetailsDTO createNewOrderDetailsDTO(Order order) {
        List<FamilyOrderDTO> orderDTOs = order.getDishes().stream().map(dish -> 
            new FamilyOrderDTO.Builder()
                .id(dish.getId())
                .name(dish.getDish().getName())
                .price(dish.getDish().getPrice())
                .isForChildren(dish.getDish().isForChildren())
                .isConsumptionBon(dish.getDish().isConsumptionBon())
                .quantity(dish.getQuantity())
                .done(dish.getDone())
                .dishId(dish.getDish().getId())
                .remarks(dish.getRemark())
                .status(dish.getStatus())
                .build()
        ).toList();

        return new OrderDetailsDTO(
            order.getId(),
            order.getFamily().getFamilyName(),
            order.getFamily().getTableNumber(),
            order.getFamily().getArrivalDateTime(),
            orderDTOs
        );
    }

    @Transactional
    public String sendOrder(KitchenOrderDTO kitchenOrderDTO) {

        List<FamilyOrderDTO> dtoList =
                Optional.ofNullable(kitchenOrderDTO.getSentOrders())
                        .orElse(Collections.emptyList());

        if (dtoList.isEmpty()) {
            return "No orders sent to the kitchen";
        }

        // --- build the parent order ------------------------------------------------
        KitchenOrder kitchenOrder = new KitchenOrder();
        kitchenOrder.setFamilyId(kitchenOrderDTO.getFamilyId());
        kitchenOrder.setTimerStart(kitchenOrderDTO.getTimerStart());


        boolean atLeastOneWasSent = false;

        // --- process every dish ----------------------------------------------------
        for (FamilyOrderDTO dto : dtoList) {

            OrderDishes orderDish = orderDishesRepository.findById(dto.getId())
                    .orElseThrow(() -> new DishException(ORDER_NOT_FOUND));

            // skip if the ticket was already pushed to the kitchen
            if (STATUS_SENT_TO_KITCHEN.equals(orderDish.getStatus())) {
                continue;
            }

            orderDish.setStatus(STATUS_SENT_TO_KITCHEN);
            orderDishesRepository.save(orderDish);        // update the original row

            // build & wire the child entity
            FamilyOrder fo = new FamilyOrder.Builder()
                    .name(dto.getName())
                    .price(dto.getPrice())
                    .isForChildren(dto.isForChildren())
                    .isConsumptionBon(dto.isConsumptionBon())
                    .quantity(dto.getQuantity())
                    .done(dto.getDone())
                    .dishId(dto.getDishId())
                    .remarks(dto.getRemarks())
                    .status(STATUS_SENT_TO_KITCHEN)
                    .build();
            fo.setKitchenOrder(kitchenOrder);             // FK column
            kitchenOrder.getFamilyOrders().add(fo);       // bidirectional integrity

            atLeastOneWasSent = true;
        }

        // nothing new? bail out
        if (!atLeastOneWasSent) {
            return "No orders sent to the kitchen";
        }

        // ONE save — thanks to CascadeType.ALL it persists every FamilyOrder too
        kitchenOrderRepository.save(kitchenOrder);

        return "Orders sent to the kitchen";
    }


    public String seperateOrder(KitchenOrderDTO kitchenOrderDTO, int sendQuantity) {
        List<FamilyOrderDTO> familyOrderDTOList = kitchenOrderDTO.getSentOrders();

        if (familyOrderDTOList.isEmpty()) {
            return "No orders to separate";
        }

        familyOrderDTOList.forEach(dish -> {
            OrderDishes orderDish = orderDishesRepository.findById(dish.getId())
                    .orElseThrow(() -> new DishException(ORDER_NOT_FOUND));

            if (STATUS_SENT_TO_KITCHEN.equals(orderDish.getStatus())) {
                throw new DishException(ORDER_ALREADY_SENT);
            }

            if (orderDish.getQuantity() <= sendQuantity) {
                throw new DishException("Invalid quantity to separate");
            }

            OrderDishes newOrderDish = new OrderDishes();
            newOrderDish.setId(UUID.randomUUID());
            newOrderDish.setOrder(orderDish.getOrder());
            newOrderDish.setDish(orderDish.getDish());
            newOrderDish.setQuantity(orderDish.getQuantity() - sendQuantity);
            newOrderDish.setRemark(orderDish.getRemark());
            newOrderDish.setStatus(orderDish.getStatus());
            orderDishesRepository.save(newOrderDish);

            orderDish.setQuantity(sendQuantity);
            orderDish.setStatus(STATUS_SENT_TO_KITCHEN);
            orderDishesRepository.save(orderDish);

            List<FamilyOrderDTO> sentOrders = kitchenOrderDTO.getSentOrders();
            List<FamilyOrder> familyOrders = sentOrders.stream()
                    .map(familyOrderDTO -> new FamilyOrder.Builder()
                        .name(familyOrderDTO.getName())
                        .price(familyOrderDTO.getPrice())
                        .isForChildren(familyOrderDTO.isForChildren())
                        .isConsumptionBon(familyOrderDTO.isConsumptionBon())
                        .quantity(familyOrderDTO.getQuantity())
                        .done(familyOrderDTO.getDone())
                        .dishId(familyOrderDTO.getDishId())
                        .remarks(familyOrderDTO.getRemarks())
                        .status(familyOrderDTO.getStatus())
                        .build()
                    ).toList();

            KitchenOrder kitchenOrder = new KitchenOrder(kitchenOrderDTO.getFamilyId(),
                    kitchenOrderDTO.getTimerStart(), null, familyOrders, 0);
            kitchenOrderRepository.save(kitchenOrder);
        });

        return "Orders separated and sent to the kitchen";
    }

    public String seperateOrder(FamilyOrderDTO familyOrderDTO, int sendQuantity) {
        OrderDishes orderDish = orderDishesRepository.findById(familyOrderDTO.getId())
                .orElseThrow(() -> new DishException(ORDER_NOT_FOUND));

        if (STATUS_SENT_TO_KITCHEN.equals(orderDish.getStatus())) {
            throw new DishException(ORDER_ALREADY_SENT);
        }

        if (sendQuantity >= orderDish.getQuantity()) {
            throw new DishException("Invalid quantity to separate");
        }

        OrderDishes newOrderDish = new OrderDishes();
        newOrderDish.setDish(orderDish.getDish());
        newOrderDish.setQuantity(orderDish.getQuantity() - sendQuantity);
        newOrderDish.setRemark(orderDish.getRemark());
        newOrderDish.setStatus(orderDish.getStatus());
        newOrderDish.setOrder(orderDish.getOrder());
        orderDishesRepository.save(newOrderDish);

        orderDish.setQuantity(sendQuantity);
        orderDishesRepository.save(orderDish);

        return "Order separated";
    }
}

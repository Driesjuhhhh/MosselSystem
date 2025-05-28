package be.pxl.research.service;

import be.pxl.research.api.request.ChangeOrderRequest;
import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.FamilyWithTableNumberDTO;
import be.pxl.research.domain.Family;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.repository.FamilyRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FamilyService {

    private static final String FAMILY_NOT_FOUND = "Family not found"; // Defined constant

    private final FamilyRepository familyRepository;
    private final OrderRepository orderRepository;
    private final OrderDishesRepository orderDishesRepository;
    private final OrderDishHelper orderDishHelper;

    public FamilyService(FamilyRepository familyRepository, OrderRepository orderRepository, OrderDishesRepository orderDishesRepository, OrderDishHelper orderDishHelper) {
        this.familyRepository = familyRepository;
        this.orderRepository = orderRepository;
        this.orderDishesRepository = orderDishesRepository;
        this.orderDishHelper = orderDishHelper;
    }

    public List<FamilyDTO> getAllFamilies() {
        List<Family> families = familyRepository.findAll();
        return families.stream()
            .map(family -> {
                Order order = orderRepository.findByFamilyId(family.getId());
                List<OrderDishes> orderDishes = orderDishesRepository.findByOrderId(order.getId());
                List<FamilyOrderDTO> familyOrders = orderDishes.stream()
                    .map(dish -> 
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
                return new FamilyDTO(
                    family.getId(),
                    family.getFamilyName(),
                    family.getArrivalDateTime(),
                    family.getTableNumber(),
                    familyOrders
                );
            }).toList();
    }

    public List<FamilyWithTableNumberDTO> getFamiliesWithTalble() {
        List<Family> families = familyRepository.findAll().stream().filter(t -> t.getTableNumber() != 0).toList();
        return families.stream()
                .map(family -> {
                    Order order = orderRepository.findByFamilyId(family.getId());
                    List<OrderDishes> orderDishes = orderDishesRepository.findByOrderId(order.getId());
                    List<FamilyOrderDTO> familyOrders = orderDishes.stream()
                            .map(dish -> 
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
                    return new FamilyWithTableNumberDTO(
                            family.getId(),
                            family.getFamilyName(),
                            family.getArrivalDateTime(),
                            family.getTableNumber(),
                            familyOrders,
                            family.getArrivedDateTime()
                    );
                })
                .toList();
    }

    public FamilyDTO getFamilyById(UUID id) {
        Family family = familyRepository.findById(id).orElseThrow(() -> new RuntimeException(FAMILY_NOT_FOUND));
        Order order = orderRepository.findByFamilyId(family.getId());
        List<OrderDishes> orderDishes = orderDishesRepository.findByOrderId(order.getId());
        List<FamilyOrderDTO> familyOrders = orderDishes.stream()
                .map(dish -> 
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
                )
                .toList();
        return new FamilyDTO(
                family.getId(),
                family.getFamilyName(),
                family.getArrivalDateTime(),
                family.getTableNumber(),
                familyOrders
        );
    }

    public FamilyDTO updateFamily(UUID id, ChangeOrderRequest orderRequest) {
        Family family = familyRepository.findById(id).orElseThrow(() -> new RuntimeException(FAMILY_NOT_FOUND));
        family.setTableNumber(orderRequest.getTableNumber());

        Order order = orderRepository.findByFamilyId(family.getId());

        UpdateOrderRequest updateOrderRequest = mapToUpdateOrderRequest(orderRequest);
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        order.setTotalCost();

        orderRepository.save(order);
        familyRepository.save(family);

        return getFamilyById(id);
    }

    public String changeTableNumber(UUID familyId, int tableNumber) {
        Family family = familyRepository.findById(familyId).orElseThrow(() -> new RuntimeException(FAMILY_NOT_FOUND));
        family.setTableNumber(tableNumber);
        familyRepository.save(family);
        return "Table number changed to " + tableNumber;
    }

    public static UpdateOrderRequest mapToUpdateOrderRequest(ChangeOrderRequest changeOrderRequest) {
        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(changeOrderRequest.getDishes());
        return updateOrderRequest;
    }
}

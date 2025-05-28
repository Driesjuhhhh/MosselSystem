package be.pxl.research.service;

import be.pxl.research.api.response.DishDTO;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.exceptions.DishException;
import org.springframework.transaction.annotation.Transactional;
import be.pxl.research.api.request.CreateOrderRequest;
import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.Dish;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.domain.Family;
import be.pxl.research.domain.Date;
import be.pxl.research.repository.FamilyRepository;
import be.pxl.research.repository.OrderRepository;
import be.pxl.research.repository.DishRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.DateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DishRepository dishRepository;

    @Autowired
    private OrderDishesRepository orderDishesRepository;

    @Autowired
    private FamilyRepository familyRepository;

    @Autowired
    private DateRepository dateRepository;

    public List<DishDTO> getDishes() {
        List<Dish> dishes = dishRepository.findAll();
        return dishes.stream().map(dish -> new DishDTO(dish.getId(), dish.getName(), dish.getPrice(), dish.isForChildren(), dish.isConsumptionBon(), dish.getRemarks())).toList();
    }

    @Transactional
    public OrderDTO placeOrder(CreateOrderRequest request) {
        if (request.getFamilyName() == null || request.getFamilyName().isEmpty()) {
            throw new DishException("Familienaam moet worden opgegeven");
        }

        if (request.getArrivalDateTime() == null || request.getArrivalDateTime().isEmpty()) {
            throw new DishException("Aankomstdatum en -tijd moeten worden opgegeven");
        }

        boolean allDishesZeroQuantity = request.getDishes().stream().allMatch(dish -> dish.getQuantity() == 0);
        if (allDishesZeroQuantity) {
            throw new DishException("Er moet minstens voor één gerecht een hoeveelheid groter dan 0 hebben");
        }

        Family family = new Family();
        family.setFamilyName(request.getFamilyName());
        family.setArrivalDateTime(request.getArrivalDateTime());


        Order order = new Order();
        order.setFamily(family);
        order.setAmountPaid(0.0);
        List<OrderDishes> orderDishesList = new ArrayList<>();

        for (DishOrderRequest dishRequest : request.getDishes()) {
            Dish dish = dishRepository.findById(dishRequest.getDishId())
                    .orElseThrow(() -> new DishException("Gerecht niet gevonden"));

            OrderDishes orderDishes = new OrderDishes();
            orderDishes.setOrder(order);
            orderDishes.setDish(dish);
            orderDishes.setQuantity(dishRequest.getQuantity());
            orderDishes.setRemark(dishRequest.getRemark());
            orderDishesList.add(orderDishes);
        }
        order.setDishes(orderDishesList);
        order.setTotalCost();

        order = orderRepository.save(order);
        family = familyRepository.save(family);
        return new OrderDTO(order.getId(), family.getFamilyName(), order.getTotalCost(), order.getAmountPaid());
    }

    public List<DateDTO> getDates() {
        List<Date> dates = dateRepository.findAll();
        return dates.stream().map(date -> new DateDTO(date.getId(), date.getDate())).toList();
    }

    public String editRemarks(UUID familyId, UUID dishId, String remarks) {
        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new DishException("Familie niet gevonden"));
        Order order = family.getOrder();

        OrderDishes orderDish = order.getDishes().stream()
                .filter(od -> od.getId().equals(dishId))
                .findFirst()
                .orElseThrow(() -> new DishException("Gerecht niet gevonden in de bestelling"));

        orderDish.setRemark(remarks);
        orderDishesRepository.save(orderDish);

        return "Opmerking succesvol gewijzigd";
    }



}

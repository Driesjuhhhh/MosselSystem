package be.pxl.research.service;

import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.domain.Dish;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderDishHelper {
        private final DishRepository dishRepository;

        public OrderDishHelper(DishRepository dishRepository) {
            this.dishRepository = dishRepository;
        }

        public void updateOrderDishes(Order order, UpdateOrderRequest updateOrderRequest) {
            List<OrderDishes> currentDishes = order.getDishes();

            for (DishOrderRequest update : updateOrderRequest.getDishes()) {
                Optional<OrderDishes> match = currentDishes.stream()
                        .filter(od -> od.getDish().getId().equals(update.getDishId()) && 
                                      ("Wachtend".equals(od.getStatus()) || od.getStatus() == null))
                        .findFirst();

                if (match.isPresent()) {
                    OrderDishes existing = match.get();

                    if (update.getQuantity() == 0) {
                        order.getDishes().remove(existing);
                    } else {
                        existing.setQuantity(update.getQuantity());
                    }
                } else if (update.getQuantity() > 0) {
                    Dish dish = dishRepository.findById(update.getDishId())
                            .orElseThrow(() -> new DishException("Gerecht niet gevonden"));

                    OrderDishes newOrderDish = new OrderDishes();
                    newOrderDish.setDish(dish);
                    newOrderDish.setOrder(order);
                    newOrderDish.setQuantity(update.getQuantity());

                    order.getDishes().add(newOrderDish);
                }
            }
        }


}

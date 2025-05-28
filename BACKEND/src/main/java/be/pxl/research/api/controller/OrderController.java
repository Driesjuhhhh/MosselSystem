package be.pxl.research.api.controller;

import be.pxl.research.api.request.CreateOrderRequest;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<OrderDTO> placeOrder(@RequestBody CreateOrderRequest request) {
        OrderDTO orderDTO = orderService.placeOrder(request);
        return ResponseEntity.ok(orderDTO);
    }

    @GetMapping("/dishes")
    public ResponseEntity<List<DishDTO>> getDishes() {
        List<DishDTO> dishes = orderService.getDishes();
        return ResponseEntity.ok(dishes);
    }

    @GetMapping("/dates")
    public ResponseEntity<List<DateDTO>> getDates() {
        List<DateDTO> dates = orderService.getDates();
        return ResponseEntity.ok(dates);
    }
}

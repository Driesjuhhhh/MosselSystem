package be.pxl.research.api.controller;

import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.KitchenOrderDTO;
import be.pxl.research.api.response.OrderDetailsDTO;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.api.response.*;
import be.pxl.research.service.FamilyService;
import be.pxl.research.service.OrderService;
import be.pxl.research.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/zaal")
public class RoomController {
    private RoomService roomService;
    private FamilyService familyService;
    private OrderService orderService;

    public RoomController(RoomService roomService, FamilyService familyService, OrderService orderService) {
        this.roomService = roomService;
        this.familyService = familyService;
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FamilyDTO> getFamilyById(@PathVariable UUID id) {
        FamilyDTO family = familyService.getFamilyById(id);
        return ResponseEntity.ok(family);
    }

    @GetMapping("/all")
    public ResponseEntity<List<OrderDetailsDTO>> getAllOrders() {
        return ResponseEntity.ok(roomService.getAllOrders());
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Test");
    }

    @PostMapping("/{familyId}/{tableNumber}")
    public ResponseEntity<String> changeTableNumber(@PathVariable UUID familyId, @PathVariable int tableNumber) {
        String response = familyService.changeTableNumber(familyId, tableNumber);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/update/{familyId}")
    public ResponseEntity<OrderDetailsDTO> updateOrder(@PathVariable UUID familyId, @RequestBody UpdateOrderRequest updateOrderRequest) {
        OrderDetailsDTO order = roomService.updateOrder(familyId, updateOrderRequest);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{familyId}/{dishId}/{remarks}")
    public ResponseEntity<String> editRemarks(@PathVariable UUID familyId, @PathVariable UUID dishId, @PathVariable String remarks) {
        String response = orderService.editRemarks(familyId, dishId, remarks);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendOrder(@RequestBody KitchenOrderDTO kitchenOrderDTO) {
       try {
        String response = roomService.sendOrder(kitchenOrderDTO);
        return ResponseEntity.ok(response);
        } catch (DishException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }


    @PostMapping("/seperate/{sendQuantity}")
    public ResponseEntity<String> seperateOrder(@RequestBody FamilyOrderDTO familyOrderDTO, @PathVariable int sendQuantity) {
        String response = roomService.seperateOrder(familyOrderDTO, sendQuantity);
        return ResponseEntity.ok(response);
    }}


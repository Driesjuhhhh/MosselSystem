package be.pxl.research.api.controller;

import be.pxl.research.api.request.AddDateRequest;
import be.pxl.research.api.request.ChangeDishRequest;
import be.pxl.research.api.request.CreateDishRequests;
import be.pxl.research.api.request.ChangeDateRequest;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.service.AdminService;
import be.pxl.research.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private AdminService adminService;

    @GetMapping("/dishes")
    public ResponseEntity<List<DishDTO>> getAllDishes() {
        List<DishDTO> dishes = orderService.getDishes();
        return ResponseEntity.ok(dishes);
    }

    @PutMapping("/dishes/{id}")
    public ResponseEntity<DishDTO> updateDish(@PathVariable UUID id, @RequestBody ChangeDishRequest updatedDish) {
        DishDTO dishDTO = adminService.updateDish(id, updatedDish);
        return ResponseEntity.ok(dishDTO);
    }

    @PostMapping("/add-dish")
    public ResponseEntity<DishDTO> addDish(@RequestBody CreateDishRequests newDish) {
        DishDTO dishDTO = adminService.addDish(newDish);
        return ResponseEntity.ok(dishDTO);
    }

    @DeleteMapping("/remove-dish/{id}")
    public ResponseEntity<Void> deleteDish(@PathVariable UUID id) {
    adminService.deleteDish(id);
    return ResponseEntity.ok().build();
    }

    @PostMapping("/add-date")
    public ResponseEntity<DateDTO> addDate(@RequestBody AddDateRequest addDateRequest) {
        DateDTO dateDTO = adminService.addDate(addDateRequest);
        return ResponseEntity.ok(dateDTO);
    }

    @DeleteMapping("/remove-date/{id}")
    public ResponseEntity<Void> removeDate(@PathVariable UUID id) {
        adminService.removeDate(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/change-date/{id}")
    public ResponseEntity<DateDTO> changeDate(@PathVariable UUID id, @RequestBody ChangeDateRequest changeDateRequest) {
        DateDTO updatedDate = adminService.changeDate(id, changeDateRequest.getNewDate());
        return ResponseEntity.ok(updatedDate); // Return the updated date as a DateDTO
    }

    @GetMapping("/dates")
    public ResponseEntity<List<DateDTO>> getDates() {
        List<DateDTO> dates = orderService.getDates();
        return ResponseEntity.ok(dates);
    }
}

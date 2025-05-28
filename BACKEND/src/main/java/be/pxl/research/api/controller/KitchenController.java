package be.pxl.research.api.controller;

import be.pxl.research.api.request.UpdateKitchenOrderRequest;
import be.pxl.research.api.response.ColorTimerDTO;
import be.pxl.research.api.response.KitchenDTO;
import be.pxl.research.api.request.StartMusselTimerRequest;

import be.pxl.research.service.KitchenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/keuken")
public class KitchenController {

    private KitchenService kitchenService;

    public KitchenController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @GetMapping()
    public ResponseEntity<List<KitchenDTO>> getKeukenOrder() {
        List<KitchenDTO> order = kitchenService.getKeukenOrder();
        return ResponseEntity.ok(order);
    }

    @GetMapping("/color")
    public ResponseEntity<List<ColorTimerDTO>> getKitchenColor() {
        List<ColorTimerDTO> color = kitchenService.getKitchenColor();
        return ResponseEntity.ok(color);
    }

    @PostMapping("/start-mussel-timer")
    public ResponseEntity<Void> startMusselTimer(@RequestBody StartMusselTimerRequest request) {
        kitchenService.startMusselTimer(request);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/updateOrderReady")
    public ResponseEntity<Void> updateOrderReadyAmount(@RequestBody UpdateKitchenOrderRequest request) {
        kitchenService.updateReadyDishes(request);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/history")
    public ResponseEntity<List<KitchenDTO>> getKitchenHistory(){
        List<KitchenDTO> history = kitchenService.getKitchenHistory();
        return ResponseEntity.ok(history);
    }

    @PutMapping("/restoreKitchenOrder/{id}")
    public ResponseEntity<Void> restoreKitchenOrder(@PathVariable UUID id) {
        kitchenService.restoreKitchenOrder(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

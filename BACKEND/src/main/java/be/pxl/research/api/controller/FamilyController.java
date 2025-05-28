package be.pxl.research.api.controller;

import be.pxl.research.api.request.ChangeOrderRequest;
import be.pxl.research.api.response.FamilyWithTableNumberDTO;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.service.FamilyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/families")
public class FamilyController {
    private FamilyService familyService;

    public FamilyController(FamilyService familyService) {
        this.familyService = familyService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<FamilyDTO>> getFamilies() {
        List<FamilyDTO> families = familyService.getAllFamilies();
        return ResponseEntity.ok(families);
    }
    @GetMapping("/all/table")
    public ResponseEntity<List<FamilyWithTableNumberDTO>> getFamiliesWithTalble() {
        List<FamilyWithTableNumberDTO> families = familyService.getFamiliesWithTalble();
        return ResponseEntity.ok(families);
    }
    @GetMapping("/{id}")
    public ResponseEntity<FamilyDTO> getFamilyById(@PathVariable UUID id) {
        FamilyDTO family = familyService.getFamilyById(id);
        return ResponseEntity.ok(family);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FamilyDTO> updateFamilyById(@PathVariable UUID id, @RequestBody ChangeOrderRequest order ) {
        FamilyDTO family = familyService.updateFamily(id, order);
        return ResponseEntity.ok(family);
    }
}

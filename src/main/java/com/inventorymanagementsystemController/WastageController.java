package com.inventorymanagementsystemController;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystemEnums.WastageReason;
import com.inventorymanagementsystemService.WastageService;

@RestController
@RequestMapping("/api/wastage")
public class WastageController {

    private final WastageService wastageService;

    public WastageController(WastageService wastageService) {
        this.wastageService = wastageService;
    }

    // Record wastage
    @PostMapping("/record")
    public ResponseEntity<String> recordWastage(
            @RequestParam String productName,
            @RequestParam int quantity,
            @RequestParam WastageReason reason) {

        wastageService.recordWastage(productName, quantity, reason);
        return ResponseEntity.ok("Wastage recorded successfully");
    }
}


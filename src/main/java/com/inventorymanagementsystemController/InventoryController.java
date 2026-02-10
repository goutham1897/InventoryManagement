package com.inventorymanagementsystemController;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemService.InventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Add incoming inventory (PENDING)
    @PostMapping("/add")
    public ResponseEntity<Inventory> addInventory(
            @RequestBody Inventory inventory) {

        Inventory savedInventory = inventoryService.addInventory(inventory);
        return new ResponseEntity<>(savedInventory, HttpStatus.CREATED);
    }

    // Get all pending inventory
    @GetMapping("/pending")
    public ResponseEntity<List<Inventory>> getPendingInventory() {

        List<Inventory> inventoryList =
                inventoryService.getPendingInventory();
        return ResponseEntity.ok(inventoryList);
    }
}


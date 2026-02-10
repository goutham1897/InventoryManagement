package com.inventorymanagementsystemController;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystemService.ApprovalService;

@RestController
@RequestMapping("/api/approval")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    // Approve inventory by ID
    @PostMapping("/approve/{inventoryId}")
    public ResponseEntity<String> approveInventory(
            @PathVariable Long inventoryId) {

        approvalService.approveInventory(inventoryId);
        return ResponseEntity.ok(
                "Inventory approved successfully");
    }
}


package com.inventorymanagementsystemService;


import org.springframework.stereotype.Service;

import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemEnums.InventoryStatus;
import com.inventorymanagementsystemGlobalExceptionHandler.ApprovalNotAllowedException;
import com.inventorymanagementsystemRepository.InventoryRepository;

@Service
public class ApprovalService {

    private final InventoryRepository inventoryRepository;
    private final ValidationService validationService;
    private final InventorySyncService inventorySyncService;

    public ApprovalService(InventoryRepository inventoryRepository,
                           ValidationService validationService,
                           InventorySyncService inventorySyncService) {
        this.inventoryRepository = inventoryRepository;
        this.validationService = validationService;
        this.inventorySyncService = inventorySyncService;
    }

    public void approveInventory(Long inventoryId) {

        Inventory inventory = inventoryRepository.findById(inventoryId)
                .orElseThrow(() ->
                        new ApprovalNotAllowedException("Inventory not found"));

        validationService.validateInventory(inventory);

        inventory.setStatus(InventoryStatus.APPROVED);
        inventoryRepository.save(inventory);

        inventorySyncService.syncInventory(inventory);
    }
}

package com.inventorymanagementsystemService;


import org.springframework.stereotype.Service;

import com.inventorymanagementsystemEntity.CentralInventory;
import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemRepository.CentralInventoryRepository;

@Service
public class InventorySyncService {

    private final CentralInventoryRepository centralInventoryRepository;

    public InventorySyncService(CentralInventoryRepository centralInventoryRepository) {
        this.centralInventoryRepository = centralInventoryRepository;
    }

    public void syncInventory(Inventory inventory) {

        CentralInventory centralInventory =
                centralInventoryRepository.findByProductName(
                        inventory.getProductName())
                .orElse(new CentralInventory(inventory.getProductName(), 0));

        centralInventory.setTotalQuantity(
                centralInventory.getTotalQuantity() + inventory.getQuantity());

        centralInventoryRepository.save(centralInventory);
    }
}

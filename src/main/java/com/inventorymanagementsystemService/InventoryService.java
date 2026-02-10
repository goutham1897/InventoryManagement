package com.inventorymanagementsystemService;





import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemEnums.InventoryStatus;
import com.inventorymanagementsystemRepository.InventoryRepository;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    // Add new incoming stock
    public Inventory addInventory(Inventory inventory) {
        inventory.setStatus(InventoryStatus.PENDING);
        inventory.setCreatedDate(LocalDateTime.now());
        return inventoryRepository.save(inventory);
    }

    // Fetch pending inventory for approval
    public List<Inventory> getPendingInventory() {
        return inventoryRepository.findByStatus(InventoryStatus.PENDING);
    }
}


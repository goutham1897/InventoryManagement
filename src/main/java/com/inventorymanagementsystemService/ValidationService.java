package com.inventorymanagementsystemService;


import org.springframework.stereotype.Service;

import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemEntity.PurchaseOrder;
import com.inventorymanagementsystemGlobalExceptionHandler.InvalidInventoryException;
import com.inventorymanagementsystemRepository.PurchaseOrderRepository;

@Service
public class ValidationService {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public ValidationService(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    public void validateInventory(Inventory inventory) {

        PurchaseOrder po = purchaseOrderRepository
                .findByProductName(inventory.getProductName())
                .orElseThrow(() ->
                        new InvalidInventoryException("Purchase order not found"));

        if (inventory.getQuantity() > po.getOrderedQuantity()) {
            throw new InvalidInventoryException("Quantity exceeds PO limit");
        }

        if (inventory.getPrice() != po.getPrice()) {
            throw new InvalidInventoryException("Price mismatch with PO");
        }
    }
}

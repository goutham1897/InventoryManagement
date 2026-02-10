package com.inventorymanagementsystemService;


import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.inventorymanagementsystemEntity.CentralInventory;
import com.inventorymanagementsystemEntity.Wastage;
import com.inventorymanagementsystemEnums.WastageReason;
import com.inventorymanagementsystemGlobalExceptionHandler.InsufficientStockException;
import com.inventorymanagementsystemRepository.CentralInventoryRepository;
import com.inventorymanagementsystemRepository.WastageRepository;

@Service
public class WastageService {

    private final CentralInventoryRepository centralInventoryRepository;
    private final WastageRepository wastageRepository;
    private final EmailService emailService;

    public WastageService(CentralInventoryRepository centralInventoryRepository,
                          WastageRepository wastageRepository,
                          EmailService emailService) {
        this.centralInventoryRepository = centralInventoryRepository;
        this.wastageRepository = wastageRepository;
        this.emailService = emailService;
    }

    public void recordWastage(String productName,
                              int quantity,
                              WastageReason reason) {

        CentralInventory inventory =
                centralInventoryRepository.findByProductName(productName)
                .orElseThrow(() ->
                        new InsufficientStockException("Product not found"));

        if (inventory.getTotalQuantity() < quantity) {
            throw new InsufficientStockException("Not enough stock");
        }

        inventory.setTotalQuantity(
                inventory.getTotalQuantity() - quantity);
        centralInventoryRepository.save(inventory);

        double wastageCost = quantity * inventory.getPrice();

        Wastage wastage = new Wastage();
        wastage.setProductName(productName);
        wastage.setQuantity(quantity);
        wastage.setCost(wastageCost);
        wastage.setReason(reason);
        wastage.setCreatedDate(LocalDateTime.now());

        wastageRepository.save(wastage);

        if (wastageCost > 50000) {
            emailService.sendWastageAlert(productName, wastageCost);
        }
    }
}


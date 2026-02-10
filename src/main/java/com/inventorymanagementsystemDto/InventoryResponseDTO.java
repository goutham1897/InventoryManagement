package com.inventorymanagementsystemDto;



import java.time.LocalDateTime;

import com.inventorymanagementsystemEnums.InventoryStatus;

public class InventoryResponseDTO {

    private Long inventoryId;
    private String productName;
    private String category;

    private int quantity;
    private double price;

    private InventoryStatus status;
    private LocalDateTime createdDate;

    // getters and setters
}


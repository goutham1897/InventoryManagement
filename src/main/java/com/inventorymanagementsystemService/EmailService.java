package com.inventorymanagementsystemService;


import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendWastageAlert(String productName, double cost) {
        // Mail integration logic
        System.out.println(
            "ALERT: Wastage exceeded for " + productName +
            " | Cost: " + cost
        );
    }

    public void sendApprovalNotification(Long inventoryId) {
        System.out.println(
            "Inventory approved with ID: " + inventoryId
        );
    }
}

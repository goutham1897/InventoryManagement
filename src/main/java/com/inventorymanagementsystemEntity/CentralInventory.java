package com.inventorymanagementsystemEntity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "central_inventory")
public class CentralInventory {

    public CentralInventory(String productName2, int i) {
		// TODO Auto-generated constructor stub
	}
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(unique = true)
    private String productName;

    private int totalQuantity;
    private double price;

    private String warehouseLocation;
    private LocalDateTime lastUpdated;
	public int getTotalQuantity() {
		// TODO Auto-generated method stub
		return 0;
	}
	public void setTotalQuantity(int i) {
		// TODO Auto-generated method stub
		
	}
	public int getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}

    // getters and setters
}


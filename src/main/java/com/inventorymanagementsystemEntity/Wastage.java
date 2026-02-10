package com.inventorymanagementsystemEntity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

import com.inventorymanagementsystemEnums.WastageReason;

@Entity
@Table(name = "wastage")
public class Wastage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wastageId;

    private String productName;
    private int quantity;
    private double cost;

    @Enumerated(EnumType.STRING)
    private WastageReason reason;

    private LocalDateTime createdDate;

	public void setProductName(String productName2) {
		// TODO Auto-generated method stub
		
	}

	public void setQuantity(int quantity2) {
		// TODO Auto-generated method stub
		
	}

	public void setCost(double wastageCost) {
		// TODO Auto-generated method stub
		
	}

	public void setReason(WastageReason reason2) {
		// TODO Auto-generated method stub
		
	}

	public void setCreatedDate(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

    // getters and setters
}


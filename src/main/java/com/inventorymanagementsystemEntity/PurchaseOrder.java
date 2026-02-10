package com.inventorymanagementsystemEntity;


import jakarta.persistence.*;

@Entity
@Table(name = "purchase_order")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long poId;

    private String supplierName;
    private String productName;

    private int orderedQuantity;
    private double price;
    private double tax;
	public int getOrderedQuantity() {
		// TODO Auto-generated method stub
		return 0;
	}
	public double getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}

    // getters and setters
}


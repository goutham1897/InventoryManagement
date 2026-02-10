package com.inventorymanagementsystemRepository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystemEntity.PurchaseOrder;

import java.util.Optional;

public interface PurchaseOrderRepository
        extends JpaRepository<PurchaseOrder, Long> {

    Optional<PurchaseOrder> findByProductName(String productName);

}


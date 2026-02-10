package com.inventorymanagementsystemRepository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystemEntity.CentralInventory;

import java.util.Optional;

public interface CentralInventoryRepository
        extends JpaRepository<CentralInventory, Long> {

    Optional<CentralInventory> findByProductName(String productName);

}

package com.inventorymanagementsystemRepository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystemEntity.Inventory;
import com.inventorymanagementsystemEnums.InventoryStatus;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByStatus(InventoryStatus status);

}


package com.inventorymanagementsystemRepository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystemEntity.Wastage;

import java.util.List;

public interface WastageRepository extends JpaRepository<Wastage, Long> {

    List<Wastage> findByProductName(String productName);

}


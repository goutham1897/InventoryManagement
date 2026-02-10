package com.inventorymanagementsystemRepository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystemEntity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}

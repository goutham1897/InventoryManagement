package com.inventorymanagementsystemEntity;


import com.inventorymanagementsystemEnums.UserRole;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    // getters and setters
}

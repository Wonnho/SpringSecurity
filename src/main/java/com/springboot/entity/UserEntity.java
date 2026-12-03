package com.springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String password;
    private String username;
    private String role;
    private boolean accountExpired;
    private boolean accountLocked;
    private boolean credentialExpired;
    private boolean enabled;

    public UserEntity(){}

    public UserEntity( String username,String password ) {
        this.id = username;
        this.password = password;
//        this.username = username;
        this.role = "ROLE_USER"; // default role
        this.accountExpired = false;
        this.accountLocked = false;
        this.credentialExpired = false;
        this.enabled = true;
    }

}

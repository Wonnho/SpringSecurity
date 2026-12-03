package com.springboot.dto;

import com.springboot.entity.UserEntity;

import java.util.function.UnaryOperator;

public record SignUp(String username,
                     String password) {
    public UserEntity toEntity(UnaryOperator<String> encode) {
        return new UserEntity(username, encode.apply(password));
    }
}

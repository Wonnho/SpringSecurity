package com.springboot.dto;

import java.util.function.UnaryOperator;

public record SignUp(String username,
                     String password
)

{
    public Userentity toEntity(UnaryOperator<String> encode) {
        return UserEntity(username,encode.apply(password));
    }
}

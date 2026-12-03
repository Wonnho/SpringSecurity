package com.springboot.controller;

import com.springboot.dto.SignUp;
import com.springboot.service.SignUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SignUpController {

    @Autowired
    SignUpService signUpService ;

    @GetMapping("/signup")
    public String signUp() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signUp(SignUp requestbody) {
        signUpService.signup(requestbody);
        return "redirect:/login";
    }
}

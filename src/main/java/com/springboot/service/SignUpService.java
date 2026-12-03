package com.springboot.service;

import com.springboot.dto.SignUp;
import com.springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignUpService {

//    @Autowired
    private final UserRepository userRepository;


    //    @Autowired
//    PasswordEncoder passwordEncoder;
    private final  PasswordEncoder passwordEncoder;

    public SignUpService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void signup(SignUp requestBody) {
//        create User Entity object
       var user=requestBody.toEntity(passwordEncoder::encode);
//     DB persistence of User information
       userRepository.save(user);
    }


}

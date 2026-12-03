package com.springboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.boot.autoconfigure.security.servlet.PathRequest.toH2Console;

@Configuration
@EnableWebSecurity // activate security settings
public class SecurityConfig {


    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }


    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //authorization rule
         http.authorizeHttpRequests(
                 registry -> registry
                .requestMatchers(toH2Console()).permitAll()
                .requestMatchers("/signup").permitAll()
                .anyRequest().authenticated()
        );
        //activate form Login authentication
        http.formLogin(
                // default setup
                Customizer.withDefaults()
        );

        //deactivate csrf
        http.csrf(
                AbstractHttpConfigurer::disable
        );
        //2. H2 콘솔이 실제로 동작하려면 추가 설정이 필요
        http.headers(
                configurer->configurer.frameOptions(
                        HeadersConfigurer.FrameOptionsConfig::disable
                )
        );

        return http.build();

    }
}



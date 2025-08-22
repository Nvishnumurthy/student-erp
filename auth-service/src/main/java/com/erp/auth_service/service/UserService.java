package com.erp.auth_service.service;

import com.erp.auth_service.dto.AuthRequest;
import com.erp.auth_service.dto.AuthResponse;
import com.erp.auth_service.dto.RegisterRequest;
import com.erp.auth_service.jwt.JwtUtil;
import com.erp.auth_service.model.User;
import com.erp.auth_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
     private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;


    public String register(RegisterRequest registerRequest){
        if(userRepository.findByUsername(registerRequest.getUsername()).isPresent()){
            throw new RuntimeException("user already registered");
        }
        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .email(registerRequest.getEmail())
                .roles(registerRequest.getRoles())
                .build();
        userRepository.save(user);
        return "user registered successfully";
    }

    public AuthResponse authenticate(AuthRequest authRequest){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername() , authRequest.getPassword())
        );

        User user = userRepository.findByUsername(authRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("user not found"));
        String token =jwtUtil.generateToken(user.getUsername() , user.getRoles());
        return   new AuthResponse(token);
  }
}

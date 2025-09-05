package com.adorn.adorn.service;

import com.adorn.adorn.repository.userRepository;
import com.adorn.adorn.dto.UserDto;
import com.adorn.adorn.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final userRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder =new BCryptPasswordEncoder();


    public User registerUser(UserDto userDto){
        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        User user= User.builder()
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .phoneNumber(userDto.getPhoneNumber())
                .role("CUSTOMER")
                .build();


        return userRepository.save(user);
    }
}

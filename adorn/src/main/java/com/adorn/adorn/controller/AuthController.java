package com.adorn.adorn.controller;

import com.adorn.adorn.dto.UserDto;
import com.adorn.adorn.model.User;
import com.adorn.adorn.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserDto userDto){
        User savedUser =userService.registerUser(userDto);
        return ResponseEntity.ok(savedUser);
    }
}

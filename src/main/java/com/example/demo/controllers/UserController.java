package com.example.demo.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.AuthenticationDto;
import com.example.demo.dtos.CreateUpdateUserDto;
import com.example.demo.entities.User;
import com.example.demo.services.UserService;

import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("register")
    public User register(@RequestBody CreateUpdateUserDto data) throws BadRequestException {
        return this.userService.register(data);
    }

    @PostMapping("login")
    public AuthenticationDto login(@RequestBody CreateUpdateUserDto data) throws BadRequestException {
        return this.userService.login(data);
    }

    @PostMapping("signout")
    public void signout(HttpServletResponse response) {
        Cookie jwtCookie = new Cookie("jwt", null);
        jwtCookie.setMaxAge(0);
        jwtCookie.setPath("/");
        jwtCookie.setHttpOnly(true);
        response.addCookie(jwtCookie);
    }

}

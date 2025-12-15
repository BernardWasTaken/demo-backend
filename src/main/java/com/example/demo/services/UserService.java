package com.example.demo.services;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.AuthenticationDto;
import com.example.demo.dtos.CreateUpdateUserDto;
import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    public User register(CreateUpdateUserDto data) throws BadRequestException {
        try {
            if (this.userRepository.findByUsername(data.getUsername()) != null) {
                throw new BadRequestException("This username is already taken");
            }
            return this.userRepository.save(new User(data.getUsername(), passwordEncoder.encode(data.getPassword())));
        } catch (Exception e) {
            throw new BadRequestException("Error in register");
        }
    }

    public AuthenticationDto login(CreateUpdateUserDto data) throws BadRequestException {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            data.getUsername(),
                            data.getPassword()));

            User user = this.userRepository.findByUsername(data.getUsername());
            if (user == null) {
                throw new BadRequestException("User with that username does not exist");
            }

            UserDetails userDetails = this.customUserDetailsService.loadUserByUsername(user.getUsername());

            String token = jwtService.generateToken(userDetails);

            return new AuthenticationDto(token, user);
        } catch (Exception e) {
            throw new BadRequestException("Error in login");
        }
    }

    public User findByUsername(String username) {
        return this.userRepository.findByUsername(username);
    }

}

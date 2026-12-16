package com.techamplifiers.employee.controller;

import com.techamplifiers.employee.dto.UserRequest;
import com.techamplifiers.employee.entity.AppUser;
import com.techamplifiers.employee.repository.UserRepository;
import com.techamplifiers.employee.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@RequestBody UserRequest request) {
        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole("USER"); // the caller must never choose the role
        userRepository.save(user);
        return Map.of("message", "Registered " + user.getUsername());
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody UserRequest request) {
        // Wrong username or password throws an exception, which becomes 401
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        AppUser user = userRepository.findByUsername(request.username()).orElseThrow();
        return Map.of("token", jwtUtil.generateToken(user.getUsername(), user.getRole()));
    }
}

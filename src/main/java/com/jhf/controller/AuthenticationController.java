package com.jhf.controller;

import com.jhf.dto.UserLoginRequest;
import com.jhf.dto.UserLoginResponse;
import com.jhf.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping
    public ResponseEntity<?> login(@RequestBody UserLoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationService.authenticate(loginRequest);

            if (authentication.isAuthenticated()) {
                UserLoginResponse responseData = authenticationService.generateAuthenticationDetails(authentication);
                return ResponseEntity.ok(responseData);
            }

            // This is a fallback; normally it shouldn't reach here if exceptions are handled properly.
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid login credentials.");

        } catch (org.springframework.security.authentication.BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password.");
        } catch (Exception e) {
            // Handle other exceptions for better debugging or fallback.
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred during login.");
        }
    }

}
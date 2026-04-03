package io.zorvyn.controller;

import io.zorvyn.dto.request.CreateUserRequest;
import io.zorvyn.dto.response.UserResponse;
import io.zorvyn.security.CustomUserDetails;
import io.zorvyn.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /**
     * Registers a new user in the system.
     * Returns 201 Created with user details on success.
     * Returns 400 Bad Request if input is invalid.
     * Returns 409 Conflict if email already exists.
     */
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody CreateUserRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Returns the profile of the currently logged in user.
     * Extracts user details from the active session.
     * Returns 401 Unauthorized if user is not logged in.
     */
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return ResponseEntity.ok(UserResponse.fromEntity(userDetails.getUser()));
    }

    
}
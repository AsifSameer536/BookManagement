package com.Project.BookManagement.controller;

import com.Project.BookManagement.dto.AuthRequestDTO;
import com.Project.BookManagement.dto.UserResponseDTO;
import com.Project.BookManagement.entity.Role;
import com.Project.BookManagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    // Endpoint: POST http://localhost:8080/api/auth/register/user
    @PostMapping("/register/user")
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody AuthRequestDTO dto) {
        return ResponseEntity.ok(userService.register(dto, Role.Role_User));
    }

    // Endpoint: POST http://localhost:8080/api/auth/register/librarian
    @PostMapping("/register/librarian")
    public ResponseEntity<UserResponseDTO> registerLibrarian(@Valid @RequestBody AuthRequestDTO dto) {
        return ResponseEntity.ok(userService.register(dto, Role.Role_Librarian));
    }
}

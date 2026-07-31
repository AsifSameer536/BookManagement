package com.Project.BookManagement.dto;

import com.Project.BookManagement.entity.Role;

public record UserResponseDTO(

        String message,
        Long id,
        String username,
        String email,
        String role

) { }

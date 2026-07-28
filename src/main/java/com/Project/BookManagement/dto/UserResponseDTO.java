package com.Project.BookManagement.dto;

import com.Project.BookManagement.entity.Role;

public record UserResponseDTO(

        Long id,
        String username,
        String role
) {
}

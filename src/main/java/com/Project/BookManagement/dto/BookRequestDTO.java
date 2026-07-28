package com.Project.BookManagement.dto;

import jakarta.validation.constraints.NotBlank;


public record BookRequestDTO(

        @NotBlank(message = "Title is required")
        String title,
        @NotBlank(message = "Author is required")
        String author
) {
}

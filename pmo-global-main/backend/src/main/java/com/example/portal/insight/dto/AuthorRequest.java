package com.example.portal.insight.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthorRequest {

    @NotBlank(message = "Author name is required")
    @Size(min = 2, max = 200, message = "Name must be between 2 and 200 characters")
    private String name;

    @NotBlank(message = "Author role is required")
    @Size(min = 2, max = 300, message = "Role must be between 2 and 300 characters")
    private String role;

    @Size(max = 500)
    private String avatar;

    @Size(max = 2000)
    private String bio;
}

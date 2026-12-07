package dev.portfolio.cadastrandousuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
        @NotBlank(message = "The name is required")
        @Size(min = 3, max = 100,
                message = "The name must be between 3 to 100 characters long")
        String nome,

        @NotBlank(message = "Email is a must!")
        @Email(message = "Invalid email!")
        @Size(max = 150, message =
                "The email must be a maximum of 150 characters")
        String email,

        @Min(value = 1, message = "Infuse a value greater than 1")
        int idade
) {
}

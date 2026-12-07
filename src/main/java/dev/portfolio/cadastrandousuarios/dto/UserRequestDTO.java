package dev.portfolio.cadastrandousuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @NotBlank(message = "Email is a must!")
        @Email(message = "Invalid email!")
        String email,

        @Min(value = 1, message = "Infuse a value greater than 1")
        int idade
) {
}

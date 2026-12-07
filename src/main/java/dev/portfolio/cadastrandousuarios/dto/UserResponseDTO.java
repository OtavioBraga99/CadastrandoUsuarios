package dev.portfolio.cadastrandousuarios.dto;

public record UserResponseDTO(
        Long id,
        String nome,
        String email,
        int idade
) {
}

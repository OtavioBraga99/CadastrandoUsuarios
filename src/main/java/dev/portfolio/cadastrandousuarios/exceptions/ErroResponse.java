package dev.portfolio.cadastrandousuarios.exceptions;

import java.time.LocalDateTime;

public record ErroResponse(
        int status,
        String message,
        LocalDateTime dateTime
) {
}

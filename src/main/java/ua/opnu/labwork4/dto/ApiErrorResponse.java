package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Стандартна структура відповіді при помилці")
public record ApiErrorResponse(
        @Schema(description = "Час виникнення помилки", example = "2026-05-25T12:00:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP-статус помилки", example = "400")
        int status,

        @Schema(description = "Назва HTTP-помилки", example = "Bad Request")
        String error,

        @Schema(description = "Детальне повідомлення про помилку", example = "Помилка валідації вхідних даних")
        String message,

        @Schema(description = "URL запиту, під час якого виникла помилка", example = "/users")
        String path,

        @Schema(description = "Мапа помилок валідації окремих полів")
        Map<String, String> errors
) {}
package com.smartworkforce.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Дані закладу для створення та оновлення")
public record VenueRequest(
        @Schema(description = "Унікальна назва", example = "Кафе на Подолі")
        @NotBlank @Size(max = 150) String name,

        @Schema(description = "Адреса", example = "вул. Сагайдачного, 1")
        @Size(max = 300) String address,

        @Schema(description = "Часовий пояс IANA", example = "Europe/Kyiv")
        @NotBlank String timeZone) {
}

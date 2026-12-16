package com.smartworkforce.dto;

import com.smartworkforce.model.Venue;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Заклад")
public record VenueResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Кафе на Подолі") String name,
        @Schema(example = "вул. Сагайдачного, 1", nullable = true) String address,
        @Schema(example = "Europe/Kyiv") String timeZone,
        Instant createdAt) {

    public static VenueResponse from(Venue venue) {
        return new VenueResponse(
                venue.getId(),
                venue.getName(),
                venue.getAddress(),
                venue.getTimeZone().getId(),
                venue.getCreatedAt());
    }
}

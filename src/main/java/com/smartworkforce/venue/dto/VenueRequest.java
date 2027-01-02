package com.smartworkforce.venue.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VenueRequest(
        @NotBlank @Size(max = 150) String name,
        @Schema(types = {"string", "null"}) @Size(max = 300) String address,
        @NotBlank String timeZone
) {
}

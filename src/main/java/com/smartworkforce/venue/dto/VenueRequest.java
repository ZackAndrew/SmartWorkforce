package com.smartworkforce.venue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VenueRequest(
        @NotBlank @Size(max = 150) String name,
        @Size(max = 300) String address,
        @NotBlank String timeZone
) {
}

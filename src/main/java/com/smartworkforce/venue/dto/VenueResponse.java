package com.smartworkforce.venue.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

public record VenueResponse(
        Long id,
        String name,
        @Schema(types = {"string", "null"}) String address,
        String timeZone,
        Instant createdAt){}
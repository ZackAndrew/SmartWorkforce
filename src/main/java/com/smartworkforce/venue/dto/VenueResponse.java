package com.smartworkforce.venue.dto;

import java.time.Instant;

public record VenueResponse(
        Long id,
        String name,
        String address,
        String timeZone,
        Instant createdAt){}
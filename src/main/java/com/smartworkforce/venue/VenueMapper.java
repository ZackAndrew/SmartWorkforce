package com.smartworkforce.venue;

import com.smartworkforce.venue.dto.VenueResponse;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {
    public VenueResponse toResponse(Venue venue) {
        return new VenueResponse(
                venue.getId(),
                venue.getName(),
                venue.getAddress(),
                venue.getTimeZone().getId(),
                venue.getCreatedAt()
        );
    }
}

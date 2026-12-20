package com.smartworkforce.venue;

import com.smartworkforce.venue.dto.VenueRequest;
import com.smartworkforce.venue.dto.VenueResponse;

import java.util.List;

public interface VenueService {
    List<VenueResponse> getVenues();

    VenueResponse getVenue(Long venueId);

    VenueResponse createVenue(VenueRequest venueRequest);

    VenueResponse updateVenue(Long venueId, VenueRequest venueRequest);

    void deleteVenue(Long venueId);
}

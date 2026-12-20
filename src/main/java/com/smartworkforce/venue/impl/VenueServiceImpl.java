package com.smartworkforce.venue.impl;

import com.smartworkforce.venue.*;
import com.smartworkforce.venue.dto.VenueRequest;
import com.smartworkforce.venue.dto.VenueResponse;
import com.smartworkforce.venue.exception.VenueAlreadyExistsException;
import com.smartworkforce.venue.exception.VenueNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    @Override
    public List<VenueResponse> getVenues() {
        return venueRepository.findAll(Sort.by("name")).stream()
                .map(venueMapper::toResponse)
                .toList();
    }

    @Override
    public VenueResponse getVenue(Long venueId) {
        return venueMapper.toResponse(findVenue(venueId));
    }

    @Override
    @Transactional
    public VenueResponse createVenue(VenueRequest venueRequest) {
        String name = venueRequest.name().strip();
        if (venueRepository.existsByName(name)) {
            throw new VenueAlreadyExistsException(name);
        }

        Venue venue = new Venue(name, venueRequest.address(), ZoneId.of(venueRequest.timeZone()));
        return venueMapper.toResponse(venueRepository.save(venue));
    }

    @Override
    @Transactional
    public VenueResponse updateVenue(Long venueId, VenueRequest venueRequest) {
        Venue venue = findVenue(venueId);

        String name = venueRequest.name().strip();
        if (venueRepository.existsByNameAndIdNot(name, venueId)) {
            throw new VenueAlreadyExistsException(name);
        }

        venue.update(name, venueRequest.address(), ZoneId.of(venueRequest.timeZone()));
        return venueMapper.toResponse(venue);
    }

    @Override
    @Transactional
    public void deleteVenue(Long venueId) {
        venueRepository.delete(findVenue(venueId));
    }

    private Venue findVenue(Long venueId) {
        return venueRepository.findById(venueId)
                .orElseThrow(() -> new VenueNotFoundException(venueId));
    }
}

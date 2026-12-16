package com.smartworkforce.service.impl;

import com.smartworkforce.dto.VenueRequest;
import com.smartworkforce.dto.VenueResponse;
import com.smartworkforce.model.Venue;
import com.smartworkforce.repository.VenueRepository;
import com.smartworkforce.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VenueServiceImpl implements VenueService {

    private final VenueRepository repository;

    @Override
    public List<VenueResponse> findAll() {
        return repository.findAll(Sort.by("name")).stream()
                .map(VenueResponse::from)
                .toList();
    }

    @Override
    public VenueResponse findById(Long id) {
        return VenueResponse.from(get(id));
    }

    @Override
    @Transactional
    public VenueResponse create(VenueRequest request) {
        String name = request.name().strip();
        if (repository.existsByName(name)) {
            throw duplicateName(name);
        }
        Venue venue = new Venue(name, request.address(), parseZone(request.timeZone()));
        return VenueResponse.from(repository.saveAndFlush(venue));
    }

    @Override
    @Transactional
    public VenueResponse update(Long id, VenueRequest request) {
        Venue venue = get(id);
        String name = request.name().strip();
        if (repository.existsByNameAndIdNot(name, id)) {
            throw duplicateName(name);
        }
        venue.update(name, request.address(), parseZone(request.timeZone()));
        return VenueResponse.from(venue);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Venue get(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Venue " + id + " not found"));
    }

    private static ZoneId parseZone(String value) {
        try {
            return ZoneId.of(value);
        } catch (DateTimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown time zone: " + value);
        }
    }

    private static ResponseStatusException duplicateName(String name) {
        return new ResponseStatusException(HttpStatus.CONFLICT, "Venue '" + name + "' already exists");
    }
}

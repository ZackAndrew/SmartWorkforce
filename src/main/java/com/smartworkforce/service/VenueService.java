package com.smartworkforce.service;

import com.smartworkforce.dto.VenueRequest;
import com.smartworkforce.dto.VenueResponse;

import java.util.List;

public interface VenueService {

    List<VenueResponse> findAll();

    VenueResponse findById(Long id);

    VenueResponse create(VenueRequest request);

    VenueResponse update(Long id, VenueRequest request);

    void delete(Long id);
}

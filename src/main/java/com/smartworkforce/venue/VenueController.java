package com.smartworkforce.venue;

import com.smartworkforce.venue.dto.VenueRequest;
import com.smartworkforce.venue.dto.VenueResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "Venues", description = "Operations related with venues")
public class VenueController {

    private final VenueService venueService;

    @GetMapping
    @Operation(summary = "Get venues", description = "Get all venues")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Got venues successfully")
    })
    public ResponseEntity<List<VenueResponse>> getVenues() {

        log.info("Getting all venues");
        return ResponseEntity.ok(venueService.getVenues());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get venue", description = "Get venue by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Got venue successfully"),
            @ApiResponse(responseCode = "404", description = "Venue not found", content = @Content)
    })
    public ResponseEntity<VenueResponse> getVenue(@PathVariable Long id) {
        log.info("Getting venue by id: {}", id);
        return ResponseEntity.ok(venueService.getVenue(id));
    }

    @PostMapping
    @Operation(summary = "Create venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created venue successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content),
            @ApiResponse(responseCode = "409", description = "Such venue already exist", content = @Content)
    })
    public ResponseEntity<VenueResponse> createVenue(@RequestBody @Valid VenueRequest venueRequest) {
        log.info("Creating new venue {}", venueRequest);
        VenueResponse venue = venueService.createVenue(venueRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(venue.id())
                .toUri();
        return ResponseEntity.created(location).body(venue);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Updated venue successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content),
            @ApiResponse(responseCode = "404", description = "Venue not found", content = @Content),
            @ApiResponse(responseCode = "409", description = "Such venue already exist", content = @Content)
    })
    public ResponseEntity<VenueResponse> updateVenue(@PathVariable Long id,
                                                     @RequestBody @Valid VenueRequest venueRequest) {
        log.info("Updating venue {}: {}", id, venueRequest);
        return ResponseEntity.ok(venueService.updateVenue(id, venueRequest));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Deleted venue successfully"),
            @ApiResponse(responseCode = "404", description = "Venue not found", content = @Content)
    })
    public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
        log.info("Deleting venue by id: {}", id);
        venueService.deleteVenue(id);
        return ResponseEntity.noContent().build();
    }
}

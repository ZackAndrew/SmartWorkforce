package com.smartworkforce.venue.exception;

public class VenueAlreadyExistsException extends RuntimeException {
    public VenueAlreadyExistsException(String venueName) {
        super("Venue with name " + venueName + " already exists");
    }
}

package com.smartworkforce.venue;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.ZoneId;

@Entity
@Table(name = "venue")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 150, nullable = false, unique = true)
    private String name;

    @Column(name = "address", length = 300)
    private String address;

    @Column(name = "time_zone", nullable = false)
    private ZoneId timeZone;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Instant createdAt;

    public Venue(String name, String address, ZoneId timeZone) {
        update(name, address, timeZone);
    }

    public void update(String name, String address, ZoneId timeZone) {
        this.name = name;
        this.address = address;
        this.timeZone = timeZone;
    }
}

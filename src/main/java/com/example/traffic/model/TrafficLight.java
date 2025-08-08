package com.example.traffic.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "traffic_light")
public class TrafficLight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    @Enumerated(EnumType.STRING)
    private LightState currentState;

    @Enumerated(EnumType.STRING)
    private Mode mode;

    private LocalDateTime lastUpdated;

    public TrafficLight() {}

    public TrafficLight(String location, LightState currentState, Mode mode) {
        this.location = location;
        this.currentState = currentState;
        this.mode = mode;
        this.lastUpdated = LocalDateTime.now();
    }

    // getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LightState getCurrentState() { return currentState; }
    public void setCurrentState(LightState currentState) { this.currentState = currentState; }

    public Mode getMode() { return mode; }
    public void setMode(Mode mode) { this.mode = mode; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}

package com.example.traffic.controller;

import com.example.traffic.model.LightState;
import com.example.traffic.model.Mode;
import com.example.traffic.model.TrafficLight;
import com.example.traffic.service.TrafficLightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/traffic-lights")
public class TrafficLightController {

    private final TrafficLightService service;

    public TrafficLightController(TrafficLightService service) {
        this.service = service;
    }

    @GetMapping
    public List<TrafficLight> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TrafficLight get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public TrafficLight create(@RequestBody TrafficLight t) {
        return service.create(t);
    }

    @PutMapping("/{id}/state")
    public ResponseEntity<TrafficLight> updateState(@PathVariable Long id, @RequestParam LightState state) {
        return ResponseEntity.ok(service.updateState(id, state));
    }

    @PutMapping("/{id}/mode")
    public ResponseEntity<TrafficLight> updateMode(@PathVariable Long id, @RequestParam Mode mode) {
        return ResponseEntity.ok(service.updateMode(id, mode));
    }
}

package com.example.traffic.service;

import com.example.traffic.model.LightState;
import com.example.traffic.model.Mode;
import com.example.traffic.model.TrafficLight;
import com.example.traffic.repository.TrafficLightRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TrafficLightService {

    private final TrafficLightRepository repo;
    private final SimpMessagingTemplate messagingTemplate;

    public TrafficLightService(TrafficLightRepository repo, SimpMessagingTemplate messagingTemplate) {
        this.repo = repo;
        this.messagingTemplate = messagingTemplate;
    }

    public List<TrafficLight> getAll() {
        return repo.findAll();
    }

    public TrafficLight getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Traffic light not found: " + id));
    }

    public TrafficLight create(TrafficLight t) {
        t.setLastUpdated(LocalDateTime.now());
        TrafficLight saved = repo.save(t);
        try { messagingTemplate.convertAndSend("/topic/traffic-updates", saved); } catch (Exception e) {}
        return saved;
    }

    public TrafficLight updateState(Long id, LightState state) {
        TrafficLight t = getById(id);
        if (t.getMode() == Mode.MANUAL || t.getMode() == Mode.AUTO) {
            t.setCurrentState(state);
            t.setLastUpdated(LocalDateTime.now());
            TrafficLight saved = repo.save(t);
            try { messagingTemplate.convertAndSend("/topic/traffic-updates", saved); } catch (Exception e) {}
            return saved;
        } else {
            throw new IllegalStateException("Invalid mode");
        }
    }

    public TrafficLight updateMode(Long id, Mode mode) {
        TrafficLight t = getById(id);
        t.setMode(mode);
        t.setLastUpdated(LocalDateTime.now());
        TrafficLight saved = repo.save(t);
        try { messagingTemplate.convertAndSend("/topic/traffic-updates", saved); } catch (Exception e) {}
        return saved;
    }
}

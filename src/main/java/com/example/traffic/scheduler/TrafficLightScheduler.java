package com.example.traffic.scheduler;

import com.example.traffic.model.LightState;
import com.example.traffic.model.Mode;
import com.example.traffic.model.TrafficLight;
import com.example.traffic.repository.TrafficLightRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TrafficLightScheduler {

    private final TrafficLightRepository repo;
    private final SimpMessagingTemplate messagingTemplate;

    public TrafficLightScheduler(TrafficLightRepository repo, SimpMessagingTemplate messagingTemplate) {
        this.repo = repo;
        this.messagingTemplate = messagingTemplate;
    }

    // cycle: RED -> GREEN -> YELLOW -> RED
    private LightState next(LightState s) {
        return switch (s) {
            case RED -> LightState.GREEN;
            case GREEN -> LightState.YELLOW;
            case YELLOW -> LightState.RED;
        };
    }

    // every 5 seconds by default; you can change in application.properties
    @Scheduled(fixedRateString = "${traffic.cycle.ms:5000}")
    public void cycleAutoLights() {
        List<TrafficLight> lights = repo.findAll();
        for (TrafficLight t : lights) {
            if (t.getMode() == Mode.AUTO) {
                t.setCurrentState(next(t.getCurrentState()));
                t.setLastUpdated(LocalDateTime.now());
                TrafficLight saved = repo.save(t);
                try { messagingTemplate.convertAndSend("/topic/traffic-updates", saved); } catch (Exception e) {}
            }
        }
    }
}

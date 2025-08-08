package com.example.traffic.repository;

import com.example.traffic.model.TrafficLight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrafficLightRepository extends JpaRepository<TrafficLight, Long> {
}

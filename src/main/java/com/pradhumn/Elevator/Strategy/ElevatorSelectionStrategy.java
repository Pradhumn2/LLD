package com.pradhumn.Elevator.Strategy;

import java.util.List;
import java.util.Optional;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.models.Request;

public interface ElevatorSelectionStrategy {
    Optional<Elevator> selectElevator(Request request, List<Elevator> elevators);
} 

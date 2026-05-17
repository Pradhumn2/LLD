package com.pradhumn.Elevator.states;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.models.Request;

public interface ElevatorState {
    // To add new request in elevator
    public void addRequest(Elevator elevator, Request request);
    // To move elevator in specific direction
    public void move(Elevator elevator);
    public Direction getDirection();
}

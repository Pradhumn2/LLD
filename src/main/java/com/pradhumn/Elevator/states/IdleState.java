package com.pradhumn.Elevator.states;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.models.Request;

public class IdleState implements ElevatorState {

    @Override
    public void addRequest(Elevator elevator, Request request) {
        if(elevator.getCurrentFloor() < request.getTargetFloor()) {
            elevator.addUpRequest(request.getTargetFloor());
        } else if(elevator.getCurrentFloor() > request.getTargetFloor()) {
            elevator.addDownRequest(request.getTargetFloor());
        }
    }

    @Override
    public void move(Elevator elevator) {
        if(!elevator.getUpRequests().isEmpty()) {
            elevator.setState(new MovingUpState());
        } else if (!elevator.getDownRequests().isEmpty()) {
            elevator.setState(new MovingDownState());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.IDLE;
    }
    
}

package com.pradhumn.Elevator.states;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.enums.RequestSource;
import com.pradhumn.Elevator.models.Request;

public class MovingDownState implements ElevatorState {

    @Override
    public void addRequest(Elevator elevator, Request request) {
        int currFloor = elevator.getCurrentFloor();
        int targetFloor = request.getTargetFloor();

        if(request.getRequestSource() == RequestSource.INTERNAL) {
            if(targetFloor > currFloor) {
                elevator.addUpRequest(targetFloor);
            } else {
                elevator.addDownRequest(targetFloor);
            }
            return;
        }

        if (request.getDirection() == Direction.DOWN && currFloor >= targetFloor) {
            elevator.addDownRequest(targetFloor);
        } else {
            elevator.addUpRequest(targetFloor);
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.DOWN;
    }

    @Override
    public void move(Elevator elevator) {
        if (elevator.getDownRequests().isEmpty()) {
            elevator.setState(new IdleState());
            return;
        }

        int nextFloor = elevator.getDownRequests().first();
        elevator.setCurrentFloor(elevator.getCurrentFloor() - 1);

        if(elevator.getCurrentFloor() == nextFloor) {
            System.out.println("Elevator id : " + elevator.getId() + " Stopped at floor " + elevator.getCurrentFloor());
            elevator.getDownRequests().pollFirst();
        }

        if(elevator.getDownRequests().isEmpty()) {
            elevator.setState(new IdleState());
        }
    }
    
}

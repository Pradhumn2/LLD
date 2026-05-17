package com.pradhumn.Elevator.states;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.enums.RequestSource;
import com.pradhumn.Elevator.models.Request;

public class MovingUpState implements ElevatorState {

    @Override
    public void addRequest(Elevator elevator, Request request) {
        int currentFloor = elevator.getCurrentFloor();
        int targetFloor = request.getTargetFloor();
        if(request.getRequestSource() == RequestSource.INTERNAL) {
            if(currentFloor <= targetFloor) {
                elevator.addUpRequest(targetFloor);
            } else {
                elevator.addDownRequest(targetFloor);
            }
            return;
        }

        if(request.getDirection() == Direction.UP && targetFloor >= currentFloor) {
            elevator.addUpRequest(targetFloor);
        } else {
            elevator.addDownRequest(targetFloor);
        }
    }

    @Override
    public Direction getDirection() { return Direction.UP; }

    @Override
    public void move(Elevator elevator) {
        if(elevator.getUpRequests().isEmpty()) {
            elevator.setState(new IdleState());
            return;
        }

        int nextFloor = elevator.getUpRequests().getFirst();
        int currentFloor = elevator.getCurrentFloor();
        elevator.setCurrentFloor(currentFloor + 1);

        if(nextFloor == elevator.getCurrentFloor()) {
            System.out.println("Elevator id : " + elevator.getId() + " Stopped at floor " + elevator.getCurrentFloor());
            elevator.getUpRequests().pollFirst();
        }

        if(elevator.getUpRequests().isEmpty()) {
            elevator.setState(new IdleState());
        }

    }
    
}

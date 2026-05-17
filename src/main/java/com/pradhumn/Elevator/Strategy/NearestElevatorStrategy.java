package com.pradhumn.Elevator.Strategy;

import java.util.List;
import java.util.Optional;

import com.pradhumn.Elevator.Elevator;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.models.Request;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy {

    @Override
    public Optional<Elevator> selectElevator(Request request, List<Elevator> elevators) {
        int minDistance = Integer.MAX_VALUE;
        Elevator elevator = null;
        for(Elevator ele: elevators) {
            if(isSuitable(ele, request)) {
                int currDistance = Math.abs(request.getTargetFloor() - ele.getCurrentFloor());
                if(currDistance < minDistance) {
                    minDistance = currDistance;
                    elevator = ele;
                }
            }
        }

        return Optional.ofNullable(elevator);
    }

    private boolean isSuitable(Elevator elevator, Request request) {
        if(elevator.getDirection() == Direction.IDLE) {
            return true;
        }

        if(elevator.getDirection() == request.getDirection()) {
            int currentElevatorFloor = elevator.getCurrentFloor();
            int requestTargetFloor = request.getTargetFloor();
            if(elevator.getDirection() == Direction.DOWN && requestTargetFloor <= currentElevatorFloor) {
                return true;
            }
            if(elevator.getDirection() == Direction.UP && requestTargetFloor >= currentElevatorFloor) {
                return true;
            }
        }
        return false;        
    }
    
}

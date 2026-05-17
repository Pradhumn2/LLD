package com.pradhumn.Elevator.models;

import com.pradhumn.Elevator.enums.RequestSource;
import com.pradhumn.Elevator.enums.Direction;


public class Request {
    int targetFloor;
    RequestSource requestSource;
    Direction direction;

    public Request(int targetFloor, RequestSource requestSource, Direction direction) {
        this.targetFloor = targetFloor;
        this.direction = direction;
        this.requestSource = requestSource;
    }

    // Getters
    public int getTargetFloor() {
        return targetFloor;
    }

    public RequestSource getRequestSource() {
        return requestSource;
    }

    public Direction getDirection() {
        return direction;
    }

    // Setters
    public void setTargetFloor(int targetFloor) {
        this.targetFloor = targetFloor;
    }

    public void setRequestSource(RequestSource requestSource) {
        this.requestSource = requestSource;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
}

package com.pradhumn.Elevator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.pradhumn.Elevator.Strategy.ElevatorSelectionStrategy;
import com.pradhumn.Elevator.Strategy.NearestElevatorStrategy;
import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.enums.RequestSource;
import com.pradhumn.Elevator.models.Request;
import com.pradhumn.Elevator.observers.ElevatorDisplay;
import com.pradhumn.Elevator.observers.ElevatorObserver;

public class ElevatorSystem {
    Map<Integer, Elevator> elevators; 
    private static ElevatorSystem elevatorSystem;
    ExecutorService executorService;
    ElevatorSelectionStrategy elevatorSelectionStrategy;
    
    private ElevatorSystem (int eleCount) {
        this.executorService = Executors.newFixedThreadPool(eleCount);
        this.elevatorSelectionStrategy = new NearestElevatorStrategy();
        ElevatorObserver elevatorObserver = new ElevatorDisplay();
        this.elevators = new HashMap<>();

        for(int i = 1;i <= eleCount; i++) {
            Elevator ele = new Elevator(i);
            ele.addObserver(elevatorObserver);
            elevators.put(i, ele);
        }
    }

    public static ElevatorSystem getInstance(int eleNum) {
        if(elevatorSystem == null) {
            elevatorSystem = new ElevatorSystem(eleNum);
        } 
        return elevatorSystem;
    }

    public void start() {
        for(Elevator elevator: elevators.values()) {
            executorService.submit(elevator);
        }
    }

    // Facade METHODS

    // External Request Hall
    public void requestElevator(int userFloor, Direction up) {
        System.out.println("\n>> EXTERNAL Request: User at floor " + userFloor + " wants to go " + up);
        Request newRequest = new Request(userFloor, RequestSource.EXTERNAL, up);
        Optional<Elevator> elevator = elevatorSelectionStrategy.selectElevator(newRequest, new ArrayList<>(elevators.values()));

        if(elevator.isPresent()) {
            elevator.get().addRequest(newRequest);
        } else {
            System.out.println("The elevators are busy, please wait");
        }
    }

    // INTERNAL Request (Cabin Call)
    public void selectFloor(int elevatorId, int destinationFloor) {
        System.out.println("\n>> INTERNAL Request: User in Elevator " + elevatorId + " selected floor " + destinationFloor);
        Elevator elevator = elevators.get(elevatorId);
        Request newRequest = new Request(destinationFloor, RequestSource.INTERNAL, Direction.IDLE);

        if(elevator != null) {
            elevator.addRequest(newRequest);
        } else {
            System.out.println("Invalid elevator ID");
        }
    }

    public void shutdown() {
        System.out.println("Shutting down elevator system...");
        for (Elevator elevator : elevators.values()) {
            elevator.stopElevator();
        }
        executorService.shutdown();
    }
}

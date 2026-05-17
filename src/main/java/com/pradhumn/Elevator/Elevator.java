package com.pradhumn.Elevator;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

import com.pradhumn.Elevator.enums.Direction;
import com.pradhumn.Elevator.models.Request;
import com.pradhumn.Elevator.observers.ElevatorObserver;
import com.pradhumn.Elevator.states.ElevatorState;
import com.pradhumn.Elevator.states.IdleState;

public class Elevator implements Runnable{
    private int ElevatorId;
    private AtomicInteger currentFloor;
    private ElevatorState state;
    private boolean isRunning = true;

    private final TreeSet<Integer> upRequests;
    private final TreeSet<Integer> downRequests;

    private final List<ElevatorObserver> observers = new ArrayList<>();

    public Elevator(int id) {
        this.ElevatorId = id;
        this.currentFloor = new AtomicInteger(1);
        this.state = new IdleState();
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a, b) -> b - a);
    }

    public ElevatorState getState() { return this.state; }
    public TreeSet<Integer> getUpRequests() { return upRequests; }
    public void addUpRequest(int floor) { upRequests.add(floor); }
    public TreeSet<Integer> getDownRequests() { return downRequests; }
    public void addDownRequest(int floor) { downRequests.add(floor); }
    public int getCurrentFloor() { return currentFloor.get(); }
    public void setCurrentFloor(int floor) { currentFloor.set(floor); }
    public List<ElevatorObserver> getObserver() { return observers; }
    public int getId() { return ElevatorId; }
    public boolean isRunning() { return isRunning; }
    
    // --- Request Handling ---
    public synchronized void addRequest(Request request) {
        System.out.println("Elevator " + ElevatorId + " processing: " + request);
        state.addRequest(this, request);
    }

    public void setState(ElevatorState state) {
        this.state = state;
        notifyObserver();
    }

    public void notifyObserver() {
        for(ElevatorObserver observer: observers) {
            observer.update(this);
        }
    }
    public void addObserver(ElevatorObserver observer) { 
        observers.add(observer); 
        observer.update(this);
    }

    public Direction getDirection() {
        return state.getDirection();
    }

    public void move() {
        state.move(this);
    }

    @Override
    public void run() {
        while(isRunning) {
            this.move();
            try {
                Thread.sleep(1000); // Simulate movement time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isRunning = false;
            }
        }
    }

    public void stopElevator() {
        this.isRunning = false;
    }
}

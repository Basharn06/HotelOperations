package com.pluralsight;

public class Room {
    // variables (what room knows)
    private int numberOfBeds;
    private double price;
    private boolean occupied;
    private boolean dirty;

    // constructor - sets starting info
    public Room(int numberOfBeds, double price) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.occupied = false;
        this.dirty = false;
    }

    // get number of beds
    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    // get price of room
    public double getPrice() {
        return price;
    }

    // check if occupied
    public boolean isOccupied() {
        return occupied;
    }

    // check if dirty
    public boolean isDirty() {
        return dirty;
    }

    // check if available (not occupied or dirty)
    public boolean isAvailable() {
        return !occupied && !dirty;
    }

    // check guest in
    public void checkIn() {
        occupied = true;
        dirty = true;
    }

    // check guest out
    public void checkout() {
        occupied = false;
        dirty = true;
    }

    // clean the room
    public void cleanRoom() {
        dirty = false;
    }
}

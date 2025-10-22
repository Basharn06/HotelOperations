package com.pluralsight;

public class Hotel {
    // what hotel knows
    private String name;
    private int numberOfSuites;
    private int numberOfRooms;
    private int bookedSuites;
    private int bookedBasicRooms;

    // constructor 1 (sets totals only)
    public Hotel(String name, int numberOfSuites, int numberOfRooms) {
        this(name, numberOfSuites, numberOfRooms, 0, 0);
    }

    // constructor 2 (sets totals + booked)
    public Hotel(String name, int numberOfSuites, int numberOfRooms, int bookedSuites, int bookedBasicRooms) {
        this.name = name;
        this.numberOfSuites = numberOfSuites;
        this.numberOfRooms = numberOfRooms;
        this.bookedSuites = bookedSuites;
        this.bookedBasicRooms = bookedBasicRooms;
    }

    // book room if available
    public boolean bookRoom(int roomsToBook, boolean isSuite) {
        if (roomsToBook <= 0) return false;

        if (isSuite) {
            if (getAvailableSuites() >= roomsToBook) {
                bookedSuites += roomsToBook;
                return true;
            }
        } else {
            if (getAvailableRooms() >= roomsToBook) {
                bookedBasicRooms += roomsToBook;
                return true;
            }
        }
        return false;
    }

    // get available suites
    public int getAvailableSuites() {
        return numberOfSuites - bookedSuites;
    }

    // get available basic rooms
    public int getAvailableRooms() {
        return numberOfRooms - bookedBasicRooms;
    }

    // get hotel name
    public String getName() {
        return name;
    }
}

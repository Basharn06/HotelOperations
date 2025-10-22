package com.pluralsight;

public class Reservation {
    // what reservation knows
    private String roomType;         // "king" or "double"
    private int numberOfNights;
    private boolean weekend;

    // set starting info
    public Reservation(String roomType, int numberOfNights, boolean weekend) {
        setRoomType(roomType);
        setNumberOfNights(numberOfNights);
        setIsWeekend(weekend);
    }

    // get room type
    public String getRoomType() {
        return roomType;
    }

    // set room type
    public void setRoomType(String roomType) {
        if (roomType == null) roomType = "double";
        roomType = roomType.toLowerCase().trim();

        if (!roomType.equals("king") && !roomType.equals("double")) {
            roomType = "double";
        }

        this.roomType = roomType;
    }

    // get nightly price
    public double getPrice() {
        double basePrice = roomType.equals("king") ? 139.00 : 124.00;
        if (weekend) basePrice *= 1.10; // weekend adds 10%
        return basePrice;
    }

    // get number of nights
    public int getNumberOfNights() {
        return numberOfNights;
    }

    // set number of nights
    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = Math.max(0, numberOfNights);
    }

    // check if weekend
    public boolean isWeekend() {
        return weekend;
    }

    // set weekend true/false
    public void setIsWeekend(boolean weekend) {
        this.weekend = weekend;
    }

    // get total price for stay
    public double getReservationTotal() {
        return getPrice() * numberOfNights;
    }
}

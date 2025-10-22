package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void IfRoomDirtyNocheckIn() {
    Room A122 = new Room(2,98);
    A122.checkIn();
    assertFalse(A122.checkIn());
    }


    @Test
    void IfRoomCleanAllowcheckIn() {
    }

    @Test
    void checkout() {
    }

    @Test
    void cleanRoom() {
    }
}
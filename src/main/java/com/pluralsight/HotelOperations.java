package com.pluralsight;

public class HotelOperations {
    public static void main(String[] args) {

        System.out.println("\n=========================================");
        System.out.println("🏨  WELCOME TO SKYLINE HOTEL OPERATIONS  ");
        System.out.println("=========================================\n");

        // 🏩 HOTEL TEST
        System.out.println("---- HOTEL BOOKING TEST ----");
        Hotel hotel = new Hotel("Skyline Hotel", 5, 20);

        boolean suitesBooked = hotel.bookRoom(2, true);
        System.out.println("✅ Booked 2 suites: " + suitesBooked);
        System.out.println("Remaining suites: " + hotel.getAvailableSuites());

        boolean roomsBooked = hotel.bookRoom(5, false);
        System.out.println("✅ Booked 5 basic rooms: " + roomsBooked);
        System.out.println("Remaining basic rooms: " + hotel.getAvailableRooms());
        System.out.println("-----------------------------------------\n");

        // 🧾 RESERVATION TEST
        System.out.println("---- RESERVATION TEST ----");
        Reservation res = new Reservation("king", 3, true);
        System.out.println("Room Type: " + res.getRoomType());
        System.out.println("Price per Night: $" + res.getPrice());
        System.out.println("Total Stay Cost: $" + res.getReservationTotal());
        System.out.println("-----------------------------------------\n");

        // 🛏 ROOM TEST
        System.out.println("---- ROOM STATUS TEST ----");
        Room room = new Room(2, 139.00);
        System.out.println("Is room available? " + room.isAvailable());
        room.checkIn();
        System.out.println("Guest checked in → Available? " + room.isAvailable());
        room.checkout();
        System.out.println("Guest checked out → Dirty? " + room.isDirty());
        room.cleanRoom();
        System.out.println("Room cleaned → Available? " + room.isAvailable());
        System.out.println("-----------------------------------------\n");

        // 👨‍💼 EMPLOYEE TEST
        System.out.println("---- EMPLOYEE PAYROLL TEST ----");
        Employee emp = new Employee("E101", "John Smith", "Front Desk", 20.00);
        emp.punchIn(9.0);   // 9:00 AM
        emp.punchOut(17.5); // 5:30 PM

        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Department: " + emp.getTotalPay());
        System.out.println("Regular Hours: " + emp.getRegularHours());
        System.out.println("Overtime Hours: " + emp.getOvertimeHours());
        System.out.println("💰 Total Pay: $" + emp.getTotalPay());
        System.out.println("-----------------------------------------\n");

        System.out.println("✅ END OF HOTEL OPERATIONS SIMULATION ✅");
        System.out.println("=========================================\n");
    }
}

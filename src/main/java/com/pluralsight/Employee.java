package com.pluralsight;

public class Employee {
    // what employee knows
    private String employeeId;
    private String name;
    private String department;
    private double payRate;
    private double hoursWorked;
    private Double startTime; // for punch tracking

    // set starting info
    public Employee(String employeeId, String name, String department, double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = 0;
        this.startTime = null;
    }

    // get employee id
    public String getEmployeeId() {
        return employeeId;
    }

    // get total hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }

    // get regular hours
    public double getRegularHours() {
        return Math.min(hoursWorked, 40);
    }

    // get overtime hours
    public double getOvertimeHours() {
        return Math.max(0, hoursWorked - 40);
    }

    // get total pay
    public double getTotalPay() {
        double regularPay = getRegularHours() * payRate;
        double overtimePay = getOvertimeHours() * payRate * 1.5;
        return regularPay + overtimePay;
    }

    // punch in (start work)
    public void punchIn(double time) {
        startTime = time;
    }

    // punch out (end work)
    public void punchOut(double time) {
        if (startTime != null) {
            double worked = time - startTime;
            if (worked > 0) hoursWorked += worked;
            startTime = null;
        }
    }

    // single punch card (bonus method)
    public void punchTimeCard(double time) {
        if (startTime == null) {
            startTime = time; // acts as punch in
        } else {
            double worked = time - startTime;
            if (worked > 0) hoursWorked += worked;
            startTime = null; // acts as punch out
        }
    }
}

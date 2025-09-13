package com.example;

public class EmployeeSalary {
    private String name;
    private int hoursWorked;
    private double hourlyRate;

    public EmployeeSalary(String name, int hoursWorked, double hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculateMonthlySalary() {
        return hoursWorked * hourlyRate;
    }

    public static void main(String[] args) {
        EmployeeSalary emp = new EmployeeSalary("Shivangi", 160, 500);
        System.out.println("Employee: " + emp.name);
        System.out.println("Monthly Salary: ₹" + emp.calculateMonthlySalary());
    }
}

package com.day2.model;


public class AdminStaff extends Staff {

    private double baseSalary;
    private int overtimeHours;
    private double hourlyRate;

    public AdminStaff(int staffId,
                      String name,
                      double baseSalary,
                      int overtimeHours,
                      double hourlyRate) {

        super(staffId, name);

        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- Admin Staff Details -----");
        System.out.println("ID : " + staffId);
        System.out.println("Name : " + name);
        System.out.println("Base Salary : " + baseSalary);
        System.out.println("Overtime Hours : " + overtimeHours);
        System.out.println("Hourly Rate : " + hourlyRate);
        System.out.println("Salary : " + calculateSalary());
    }
}
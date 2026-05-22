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

        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        if (overtimeHours < 0) {
            throw new IllegalArgumentException("Overtime hours cannot be negative.");
        }
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }

    @Override
    public String toString() {
        return "\n----- Admin Staff Details -----" +
                "\nID : " + staffId +
                "\nName : " + name +
                "\nBase Salary : " + baseSalary +
                "\nOvertime Hours : " + overtimeHours +
                "\nHourly Rate : " + hourlyRate +
                "\nSalary : " + calculateSalary();
    }
}
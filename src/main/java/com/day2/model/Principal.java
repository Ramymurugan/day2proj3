package com.day2.model;

public class Principal extends Teacher {

    private double allowance;

    public Principal(int staffId,
                     String name,
                     String subject,
                     double baseSalary,
                     double incentive,
                     double allowance) {

        super(staffId, name, subject, baseSalary, incentive);

        if (allowance < 0) {
            throw new IllegalArgumentException("Allowance cannot be negative.");
        }

        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + allowance;
    }

    @Override
    public String toString() {
        return "\n----- Principal Details -----" +
                "\nID : " + staffId +
                "\nName : " + name +
                "\nSubject : " + subject +
                "\nAllowance : " + allowance +
                "\nSalary : " + calculateSalary();
    }
}
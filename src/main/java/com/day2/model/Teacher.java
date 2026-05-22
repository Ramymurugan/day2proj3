package com.day2.model;

public class Teacher extends Staff {

    protected String subject;
    protected double baseSalary;
    protected double incentive;

    public Teacher(int staffId,
                   String name,
                   String subject,
                   double baseSalary,
                   double incentive) {

        super(staffId, name);

        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        if (incentive < 0) {
            throw new IllegalArgumentException("Incentive cannot be negative.");
        }

        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + incentive;
    }

    @Override
    public String toString() {
        return "\n----- Teacher Details -----" +
                "\nID : " + staffId +
                "\nName : " + name +
                "\nSubject : " + subject +
                "\nSalary : " + calculateSalary();
    }
}
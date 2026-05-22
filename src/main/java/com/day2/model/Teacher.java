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

        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + incentive;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- Teacher Details -----");
        System.out.println("ID : " + staffId);
        System.out.println("Name : " + name);
        System.out.println("Subject : " + subject);
        System.out.println("Salary : " + calculateSalary());
    }
}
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

        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + allowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- Principal Details -----");
        System.out.println("ID : " + staffId);
        System.out.println("Name : " + name);
        System.out.println("Subject : " + subject);
        System.out.println("Allowance : " + allowance);
        System.out.println("Salary : " + calculateSalary());
    }
}
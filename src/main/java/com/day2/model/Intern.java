package com.day2.model;

public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId,
                  String name,
                  double stipend) {

        super(staffId, name);

        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- Intern Details -----");
        System.out.println("ID : " + staffId);
        System.out.println("Name : " + name);
        System.out.println("Stipend : " + stipend);
        System.out.println("Tax : 0");
        System.out.println("Salary : " + calculateSalary());
    }
}
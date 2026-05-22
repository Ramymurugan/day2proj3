package com.day2.model;

public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId,
                  String name,
                  double stipend) {

        super(staffId, name);

        if (stipend < 0) {
            throw new IllegalArgumentException("Stipend cannot be negative.");
        }
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }

    @Override
    public String toString() {
        return "\n----- Intern Details -----" +
                "\nID : " + staffId +
                "\nName : " + name +
                "\nStipend : " + stipend +
                "\nTax : 0" +
                "\nSalary : " + calculateSalary();
    }
}
package com.day2.model;

public abstract class Staff {

    protected int staffId;
    protected String name;

    public Staff(int staffId, String name) {
        this.staffId = staffId;
        this.name = name;
    }

    public abstract double calculateSalary();

    public abstract void displayDetails();

    public String getName() {
        return name;
    }
}


package com.day2.service;

import com.day2.model.Staff;
import java.util.ArrayList;

public class StaffService {

    private ArrayList<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {

        staffList.add(staff);

        System.out.println(staff.getName() + " Added Successfully!");
    }

    public void displayAllStaff() {

        System.out.println("\n===== STAFF DETAILS =====");

        for (Staff staff : staffList) {
            staff.displayDetails();
        }
    }

    public void calculateTotalSalaryPayout() {

        double total = 0;

        for (Staff staff : staffList) {
            total += staff.calculateSalary();
        }

        System.out.println("\n===== TOTAL SALARY PAYOUT =====");
        System.out.println("Total Salary : " + total);
    }
}



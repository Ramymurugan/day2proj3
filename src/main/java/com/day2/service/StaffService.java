package com.day2.service;

import com.day2.model.Staff;
import java.util.ArrayList;
import java.util.List;

public class StaffService {

    private final List<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public List<Staff> getStaffList() {
        // Return a new list to prevent external modification of the internal list
        return new ArrayList<>(staffList);
    }

    public double getTotalSalaryPayout() {

        double totalSalary = 0;

        for (Staff staff : staffList) {
            totalSalary += staff.calculateSalary();
        }
        return totalSalary;
    }
}
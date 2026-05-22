package com.day2.main;

import com.day2.service.StaffService;
import com.day2.model.AdminStaff;
import com.day2.model.Intern;
import com.day2.model.Principal;
import com.day2.model.Teacher;

public class Main {

    public static void main(String[] args) {

        StaffService service = new StaffService();

        Teacher teacher = new Teacher(
                101,
                "Ram",
                "Mathematics",
                40000,
                5000
        );

        Principal principal = new Principal(
                102,
                "Suresh",
                "Physics",
                60000,
                10000,
                15000
        );

        AdminStaff admin = new AdminStaff(
                201,
                "Priya",
                30000,
                10,
                500
        );

        Intern intern = new Intern(
                301,
                "Kumar",
                10000
        );

        service.addStaff(teacher);
        service.addStaff(principal);
        service.addStaff(admin);
        service.addStaff(intern);

        service.displayAllStaff();

        service.calculateTotalSalaryPayout();
    }
}


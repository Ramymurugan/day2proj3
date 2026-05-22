package com.day2.main;

import com.day2.model.AdminStaff;
import com.day2.model.Intern;
import com.day2.model.Principal;
import com.day2.model.Teacher;
import com.day2.model.Staff;
import com.day2.service.StaffService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            StaffService service = new StaffService();

            System.out.print("Enter number of staff members: ");
            int count = readInt(scanner);

            for (int i = 1; i <= count; i++) {
                System.out.println("\nEnter details for staff " + i);
                System.out.println("1. Teacher");
                System.out.println("2. Principal");
                System.out.println("3. Admin Staff");
                System.out.println("4. Intern");
                System.out.print("Enter staff type: ");
                int choice = readInt(scanner);

                System.out.print("Enter staff ID: ");
                int staffId = readInt(scanner);

                System.out.print("Enter name: ");
                String name = scanner.nextLine();

                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter subject: ");
                            String teacherSubject = scanner.nextLine();
                            System.out.print("Enter base salary: ");
                            double teacherBaseSalary = readDouble(scanner);
                            System.out.print("Enter incentive: ");
                            double incentive = readDouble(scanner);
                            service.addStaff(new Teacher(staffId, name, teacherSubject, teacherBaseSalary, incentive));
                            break;
                        case 2:
                            System.out.print("Enter subject: ");
                            String principalSubject = scanner.nextLine();
                            System.out.print("Enter base salary: ");
                            double principalBaseSalary = readDouble(scanner);
                            System.out.print("Enter incentive: ");
                            double principalIncentive = readDouble(scanner);
                            System.out.print("Enter allowance: ");
                            double allowance = readDouble(scanner);
                            service.addStaff(new Principal(staffId, name, principalSubject, principalBaseSalary, principalIncentive, allowance));
                            break;
                        case 3:
                            System.out.print("Enter base salary: ");
                            double adminBaseSalary = readDouble(scanner);
                            System.out.print("Enter overtime hours: ");
                            int overtimeHours = readInt(scanner);
                            System.out.print("Enter hourly rate: ");
                            double hourlyRate = readDouble(scanner);
                            service.addStaff(new AdminStaff(staffId, name, adminBaseSalary, overtimeHours, hourlyRate));
                            break;
                        case 4:
                            System.out.print("Enter stipend: ");
                            double stipend = readDouble(scanner);
                            service.addStaff(new Intern(staffId, name, stipend));
                            break;
                        default:
                            System.out.println("Invalid staff type. Please try again.");
                            i--; // Decrement to re-do this iteration
                            break;
                    }
                    System.out.println(name + " Added Successfully!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage() + " Please re-enter details for this staff member.");
                    i--; // Decrement to re-do this iteration
                }
            }

            // Display results
            System.out.println("\n===== STAFF DETAILS =====");
            List<Staff> staffList = service.getStaffList();
            if (staffList.isEmpty()) {
                System.out.println("No staff members were added.");
            } else {
                for (Staff staff : staffList) {
                    System.out.println(staff); // Calls toString()
                }
            }

            System.out.println("\n===== TOTAL SALARY PAYOUT =====");
            System.out.println("Total Salary : " + service.getTotalSalaryPayout());
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a whole number: ");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}

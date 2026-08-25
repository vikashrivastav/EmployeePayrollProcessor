package com.payroll;

import java.util.Scanner;

public class EmployeePayroll {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int employeeId;
        String employeeName;
        double basicSalary;

        // Employee ID Input
        System.out.print("Enter Employee ID: ");
        employeeId = scanner.nextInt();

        while (employeeId <= 0) {
            System.out.println("Invalid Employee ID. Please enter a positive number.");
            System.out.print("Enter Employee ID: ");
            employeeId = scanner.nextInt();
        }

        scanner.nextLine();

        // Employee Name Input
        System.out.print("Enter Employee Name: ");
        employeeName = scanner.nextLine();

        while (employeeName.trim().isEmpty()) {
            System.out.println("Employee name cannot be empty.");
            System.out.print("Enter Employee Name: ");
            employeeName = scanner.nextLine();
        }

        // Basic Salary Input
        System.out.print("Enter Basic Salary: ");
        basicSalary = scanner.nextDouble();

        while (basicSalary <= 0) {
            System.out.println("Invalid salary. Please enter a positive amount.");
            System.out.print("Enter Basic Salary: ");
            basicSalary = scanner.nextDouble();
        }

        // Create Employee Object
        Employee employee = new Employee(
                employeeId,
                employeeName,
                basicSalary
        );

        // Allowances
        double hra = PayrollCalculator.calculateHRA(basicSalary);
        double da = PayrollCalculator.calculateDA(basicSalary);
        double otherAllowance =
                PayrollCalculator.calculateOtherAllowance(basicSalary);

        double totalAllowances = hra + da + otherAllowance;

        // Gross Salary
        double grossSalary = basicSalary + totalAllowances;

        // Tax
        double tax = PayrollCalculator.calculateTax(grossSalary);

        // Deductions
        double pf = PayrollCalculator.calculatePF(basicSalary);
        double insurance = 1000;
        double totalDeductions = pf + insurance;

        // Net Salary
        double netSalary =
                grossSalary - totalDeductions - tax;

        // Tax Category
        String taxCategory =
                PayrollCalculator.determineTaxCategory(grossSalary);

        // Payroll Output
        System.out.println("\n========================================");
        System.out.println("           EMPLOYEE PAYROLL");
        System.out.println("========================================");

        System.out.println("\nEmployee Details");
        System.out.println("----------------------------------------");
        System.out.println("Employee ID      : " + employee.getEmployeeId());
        System.out.println("Employee Name    : " + employee.getEmployeeName());

        System.out.printf("Basic Salary     : ₹%,.2f%n",
                employee.getBasicSalary());

        System.out.println("\nAllowances");
        System.out.println("----------------------------------------");
        System.out.printf("HRA              : ₹%,.2f%n", hra);
        System.out.printf("DA               : ₹%,.2f%n", da);
        System.out.printf("Other Allowance  : ₹%,.2f%n", otherAllowance);
        System.out.printf("Total Allowances : ₹%,.2f%n", totalAllowances);

        System.out.println("\nSalary Calculation");
        System.out.println("----------------------------------------");
        System.out.printf("Gross Salary     : ₹%,.2f%n", grossSalary);

        System.out.println("\nDeductions");
        System.out.println("----------------------------------------");
        System.out.printf("PF               : ₹%,.2f%n", pf);
        System.out.printf("Insurance        : ₹%,.2f%n", insurance);
        System.out.printf("Total Deductions : ₹%,.2f%n", totalDeductions);

        System.out.println("\nTax Information");
        System.out.println("----------------------------------------");
        System.out.printf("Tax              : ₹%,.2f%n", tax);
        System.out.println("Tax Category     : " + taxCategory);

        System.out.println("\n========================================");
        System.out.printf("Net Salary       : ₹%,.2f%n", netSalary);
        System.out.println("========================================");

        scanner.close();
    }
}
package com.payroll;

public class PayrollCalculator {

    public static double calculateHRA(double basicSalary) {

        return basicSalary * 20 / 100;
    }

    public static double calculateDA(double basicSalary) {

        return basicSalary * 10 / 100;
    }

    public static double calculateOtherAllowance(double basicSalary) {

        return basicSalary * 5 / 100;
    }

    public static double calculatePF(double basicSalary) {

        return basicSalary * 5 / 100;
    }

    public static double calculateTax(double grossSalary) {

        if (grossSalary <= 30000) {

            return 0;
        }
        else if (grossSalary <= 50000) {

            return grossSalary * 5 / 100;
        }
        else if (grossSalary <= 100000) {

            return grossSalary * 10 / 100;
        }
        else {

            return grossSalary * 15 / 100;
        }
    }

    public static String determineTaxCategory(double grossSalary) {

        if (grossSalary <= 30000) {

            return "No Tax";
        }
        else if (grossSalary <= 50000) {

            return "Low Tax";
        }
        else if (grossSalary <= 100000) {

            return "Medium Tax";
        }
        else {

            return "High Tax";
        }
    }
}
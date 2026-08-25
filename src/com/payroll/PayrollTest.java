package com.payroll;

public class PayrollTest {

    public static void checkTest(
            String testName,
            double actual,
            double expected) {

        if (Math.abs(actual - expected) < 0.01) {

            System.out.println("PASS - " + testName);

        } else {

            System.out.println(
                    "FAIL - " + testName
                    + " | Expected: " + expected
                    + " | Actual: " + actual
            );
        }
    }

    public static void main(String[] args) {

        // Test 1
        checkTest(
                "HRA - 40000",
                PayrollCalculator.calculateHRA(40000),
                8000
        );

        // Test 2
        checkTest(
                "DA - 40000",
                PayrollCalculator.calculateDA(40000),
                4000
        );

        // Test 3
        checkTest(
                "Other Allowance - 40000",
                PayrollCalculator.calculateOtherAllowance(40000),
                2000
        );

        // Test 4
        checkTest(
                "PF - 40000",
                PayrollCalculator.calculatePF(40000),
                2000
        );

        // Test 5
        checkTest(
                "Tax - Gross 30000",
                PayrollCalculator.calculateTax(30000),
                0
        );

        // Test 6
        checkTest(
                "Tax - Gross 40000",
                PayrollCalculator.calculateTax(40000),
                2000
        );

        // Test 7
        checkTest(
                "Tax - Gross 60000",
                PayrollCalculator.calculateTax(60000),
                6000
        );

        // Test 8
        checkTest(
                "Tax - Gross 120000",
                PayrollCalculator.calculateTax(120000),
                18000
        );

        // Test 9
        checkTest(
                "Tax Category - 25000",
                PayrollCalculator.determineTaxCategory(25000).equals("No Tax") ? 1 : 0,
                1
        );

        // Test 10
        checkTest(
                "Tax Category - 75000",
                PayrollCalculator.determineTaxCategory(75000).equals("Medium Tax") ? 1 : 0,
                1
        );
    }
}
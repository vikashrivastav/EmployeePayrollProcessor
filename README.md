# Employee Payroll Processor

## Overview

Employee Payroll Processor is a console-based Java application that calculates employee payroll information based on the employee's basic salary.

The application calculates:

- Basic Salary
- HRA
- DA
- Other Allowance
- Gross Salary
- PF
- Insurance
- Total Deductions
- Tax
- Tax Category
- Net Salary

---

## Features

- Employee ID validation
- Employee name validation
- Basic salary validation
- Employee object creation using OOP
- HRA calculation
- DA calculation
- Other allowance calculation
- Gross salary calculation
- PF calculation
- Insurance deduction
- Tax calculation
- Tax category determination
- Net salary calculation
- Automated payroll calculation tests

---

## Technologies Used

- Java
- Object-Oriented Programming
- Eclipse IDE
- Scanner
- Conditional Statements
- Loops
- Methods
- Git
- GitHub

---

## Project Structure

```text
EmployeePayrollProcessor
│
├── src
│   └── com.payroll
│       ├── Employee.java
│       ├── EmployeePayroll.java
│       ├── PayrollCalculator.java
│       └── PayrollTest.java
│
└── README.md

```

## Class Responsibilities

### Employee.java

Represents an employee and stores:

- Employee ID
- Employee Name
- Basic Salary

The class demonstrates encapsulation using private fields, a constructor, and getter methods.

### PayrollCalculator.java

Contains the payroll calculation methods:

- `calculateHRA()`
- `calculateDA()`
- `calculateOtherAllowance()`
- `calculatePF()`
- `calculateTax()`
- `determineTaxCategory()`

### EmployeePayroll.java

Contains the main application flow:

1. Accept employee input
2. Validate input
3. Create Employee object
4. Calculate payroll
5. Display payroll report

### PayrollTest.java

Contains automated tests that verify the payroll calculation methods produce the expected results.

---

## Salary Calculation Rules

### Allowances

| Component | Calculation |
|---|---|
| HRA | 20% of Basic Salary |
| DA | 10% of Basic Salary |
| Other Allowance | 5% of Basic Salary |

### Gross Salary

```text
Gross Salary = Basic Salary + Total Allowances
```

### Deductions

| Component | Calculation |
|---|---|
| PF | 5% of Basic Salary |
| Insurance | ₹1,000 |

```text
Total Deductions = PF + Insurance
```

### Net Salary

```text
Net Salary = Gross Salary - Total Deductions - Tax
```

---

## Tax Rules

| Gross Salary | Tax Rate | Tax Category |
|---:|---:|---|
| Up to ₹30,000 | 0% | No Tax |
| ₹30,001 – ₹50,000 | 5% | Low Tax |
| ₹50,001 – ₹1,00,000 | 10% | Medium Tax |
| Above ₹1,00,000 | 15% | High Tax |

---

## How to Run

### Prerequisites

- Java JDK
- Eclipse IDE

### Steps

1. Open Eclipse.
2. Open the `EmployeePayrollProcessor` project.
3. Open `EmployeePayroll.java`.
4. Run it as a Java Application.
5. Enter the Employee ID.
6. Enter the Employee Name.
7. Enter the Basic Salary.
8. The application displays the complete payroll report.

---

## Sample Input

```text
Employee ID: 101
Employee Name: Vikas Shrivastava
Basic Salary: 40000
```

## Sample Output

```text
========================================
           EMPLOYEE PAYROLL
========================================

Employee Details
----------------------------------------
Employee ID      : 101
Employee Name    : Vikas Shrivastava
Basic Salary     : ₹40,000.00

Allowances
----------------------------------------
HRA              : ₹8,000.00
DA               : ₹4,000.00
Other Allowance  : ₹2,000.00
Total Allowances : ₹14,000.00

Salary Calculation
----------------------------------------
Gross Salary     : ₹54,000.00

Deductions
----------------------------------------
PF               : ₹2,000.00
Insurance        : ₹1,000.00
Total Deductions : ₹3,000.00

Tax Information
----------------------------------------
Tax              : ₹5,400.00
Tax Category     : Medium Tax

========================================
Net Salary       : ₹45,600.00
========================================
```

---

## Testing

The project includes `PayrollTest.java`, which tests the payroll calculation methods.

Current test cases include:

1. HRA calculation
2. DA calculation
3. Other allowance calculation
4. PF calculation
5. Tax calculation for ₹30,000 gross salary
6. Tax calculation for ₹40,000 gross salary
7. Tax calculation for ₹60,000 gross salary
8. Tax calculation for ₹1,20,000 gross salary
9. No Tax category
10. Medium Tax category

Run `PayrollTest.java` as a Java Application to execute the tests.

Expected result:

```text
PASS - HRA - 40000
PASS - DA - 40000
PASS - Other Allowance - 40000
PASS - PF - 40000
PASS - Tax - Gross 30000
PASS - Tax - Gross 40000
PASS - Tax - Gross 60000
PASS - Tax - Gross 120000
PASS - Tax Category - 25000
PASS - Tax Category - 75000
```

---

## Future Improvements

- Add a graphical user interface
- Store employee records in a database
- Support multiple employees
- Add employee search
- Add employee update and deletion
- Export payroll reports
- Add proper unit testing with JUnit
- Add logging
- Add exception handling for invalid input types
- Add automated CI/CD using GitHub Actions

---

## Author

**Vikas Shrivastava**

Java Full Stack Developer — Fresher
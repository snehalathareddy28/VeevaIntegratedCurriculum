package org.example.Part_A.PayrollSystem;

public class Main {

    public static void main(String[] args) {

        // Creating PayrollManager object
        PayrollManager payroll = new PayrollManager();

        // Adding full-time employees
        payroll.addEmployee(
                new FullTimeEmployee(101, "Alice", "IT", 60000, 10000));

        payroll.addEmployee(
                new ContractEmployee(102, "Bob", "IT", 500, 100));

        payroll.addEmployee(
                new FullTimeEmployee(103, "Charlie", "HR", 55000, 5000));

        // Display department-wise salary
        System.out.println("Department-wise Total Salary: "
                + payroll.getDepartmentWiseTotalSalary());

        // Set salary threshold
        double threshold = 55000;

        // Display employees earning above threshold
        System.out.println("Top Earners (> " + threshold + "): "
                + payroll.getTopEarners(threshold));
    }
}
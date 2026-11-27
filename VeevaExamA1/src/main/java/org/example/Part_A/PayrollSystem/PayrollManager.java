package org.example.Part_A.PayrollSystem;

import org.example.Part_A.PayrollSystem.Employee;

import java.util.*;
import java.util.stream.Collectors;

class PayrollManager {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    // Calculate total salary department-wise
    public Map<String, Double> getDepartmentWiseTotalSalary() {

        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::calculateSalary)
                ));
    }

    // Get employees earning more than the given threshold
    public List<String> getTopEarners(double threshold) {

        return employees.stream()
                .filter(e -> e.calculateSalary() > threshold)
                .map(Employee::getName)
                .sorted()
                .collect(Collectors.toList());
    }
}
package com.company.taskassignment;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employee.addEmp(new Employee(101, "Alice", 50000));
        Employee.addEmp(new Employee(102, "Bob", 60000));
        Employee.addEmp(new Employee(103, "Charlie", 55000));

        List<Employee> allEmployees = Employee.fetchAll();

        System.out.println("----- Employee List -----");
        for (Employee e : allEmployees) {
            System.out.println(e);
        }
    }
}

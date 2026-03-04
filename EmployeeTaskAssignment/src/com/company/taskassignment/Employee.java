package com.company.taskassignment;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private int eid;
    private String name;
    private double sal;

    public Employee(int eid, String name, double sal) {
        this.eid = eid;
        this.name = name;
        this.sal = sal;
    }

    public int getEid() {
        return eid;
    }

    public String getName() {
        return name;
    }

    public double getSal() {
        return sal;
    }

    @Override
    public String toString() {
        return "Employee [ID=" + eid + ", Name=" + name + ", Salary=" + sal + "]";
    }

    private static List<Employee> employees = new ArrayList<>();

    public static void addEmp(Employee e) {
        employees.add(e);
        System.out.println("Employee added successfully!");
    }

    public static List<Employee> fetchAll() {
        return employees;
    }
}

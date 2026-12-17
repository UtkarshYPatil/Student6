package com.employee.model;

public class Employee {
    private int empId;
    private String name;
    private String department;
    private String email;
    private double salary;

    public Employee(int empId, String name, String department, String email, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.email = email;
        this.salary = salary;
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public double getSalary() { return salary; }
}

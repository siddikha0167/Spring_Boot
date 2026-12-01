package com.example.D9.Model;

public class Employee {
    private int employeeID;
    private String employeeName;
    private String department;
    private double salary;

    Employee(int id,String name,String dept,double sal){
        this.employeeID=id;
        this.employeeName=name;
        this.department=dept;
        this.salary=sal;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override 
    public  String toString(){
        return  "ID: " + employeeID +
               ", Name: " + employeeName +
               ", Department: " + department +
               ", Salary: " + salary;
    }
    
}

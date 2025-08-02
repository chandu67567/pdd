package com.simats.ewp2;

public class EmployeeModel {
     String name, department;

    public EmployeeModel(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }
}

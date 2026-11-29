package com.example.prision_management.Users;

import com.example.prision_management.User;

public class RehabilitationOfficer extends User {
    private String employeeId;
    private String department;

    public RehabilitationOfficer(String userID, String password, String name, String contact,
                                 String employeeId, String department) {
        super(userID, password, name, contact);
        this.employeeId = employeeId;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "RehabilitationOfficer{" +
                "userID='" + userID + '\'' +
                ", name='" + name + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
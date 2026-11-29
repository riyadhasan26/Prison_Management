package com.example.prision_management.Users;

import com.example.prision_management.User;

public class Visitor extends User {
    private String phoneNumber;

    public Visitor(String userID, String password, String name, String phoneNumber) {
        super(userID, password, name, phoneNumber);
        this.phoneNumber = phoneNumber;
    }

    public String getVisitorName() {
        return name;
    }

    public void setVisitorName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.contact = phoneNumber;
    }
    public String getVisitorId() {
        return userID;
    }

    public void updateVisitorInformation(String name, String phone) {
        setVisitorName(name);
        setPhoneNumber(phone);
    }
    @Override
    public String toString() {
        return "Visitor{" +
                "userID='" + userID + '\'' +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}


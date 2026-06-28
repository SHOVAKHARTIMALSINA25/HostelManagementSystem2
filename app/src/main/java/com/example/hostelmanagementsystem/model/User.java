package com.example.hostelmanagementsystem.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String role; // "super_admin", "owner", "guest"
    private String phone;
    private String address;
    private String gender;
    private boolean isPreviousGuest; // To mark "Previous Guest" in requests

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public boolean isPreviousGuest() { return isPreviousGuest; }
}

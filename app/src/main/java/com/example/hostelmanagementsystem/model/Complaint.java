package com.example.hostelmanagementsystem.model;

public class Complaint {
    private int id;
    private String subject;
    private String description;
    private String status; // "Pending" or "Resolved"
    private String date;

    public Complaint(String subject, String description, String status, String date) {
        this.subject = subject;
        this.description = description;
        this.status = status;
        this.date = date;
    }

    public int getId() { return id; }
    public String getSubject() { return subject; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getDate() { return date; }
}

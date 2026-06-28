package com.example.hostelmanagementsystem.model;

import java.util.Date;
import java.util.Calendar;

public class Booking {
    private int id;
    private String hostelName;
    private String status; // "Pending", "Valid", "Accepted", "Cancelled"
    private String roomType; // "1 Seater", "2 Seater", etc.
    private String bookingDate; // The date they want to arrive
    private String createdAt;
    private boolean isPreviousGuest;
    private String idProofPhoto; // Base64 or URL

    public Booking(String hostelName, String roomType, String bookingDate) {
        this.hostelName = hostelName;
        this.roomType = roomType;
        this.bookingDate = bookingDate;
        this.status = "Pending";
    }

    // Logic: Is the selected date within 1 week?
    public static boolean isDateValid(Calendar selectedDate) {
        Calendar oneWeekFromNow = Calendar.getInstance();
        oneWeekFromNow.add(Calendar.DAY_OF_YEAR, 7);
        return !selectedDate.after(oneWeekFromNow);
    }

    public String getHostelName() { return hostelName; }
    public String getStatus() { return status; }
    public String getBookingDate() { return bookingDate; }
    public String getRoomType() { return roomType; }
    public boolean isPreviousGuest() { return isPreviousGuest; }
}

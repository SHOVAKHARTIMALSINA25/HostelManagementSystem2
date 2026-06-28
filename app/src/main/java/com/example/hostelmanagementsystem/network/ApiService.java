package com.example.hostelmanagementsystem.network;

import com.example.hostelmanagementsystem.model.LoginRequest;
import com.example.hostelmanagementsystem.model.LoginResponse;
import com.example.hostelmanagementsystem.model.RegisterRequest;
import com.example.hostelmanagementsystem.model.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @POST("login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    @POST("register")
    Call<RegisterResponse> register(@Body RegisterRequest registerRequest);

    @POST("complaints")
    Call<Void> sendComplaint(@Body com.example.hostelmanagementsystem.model.Complaint complaint);

    @GET("complaints")
    Call<java.util.List<com.example.hostelmanagementsystem.model.Complaint>> getComplaints();

    // Add more endpoints as needed for Rooms, Bookings, etc.
}

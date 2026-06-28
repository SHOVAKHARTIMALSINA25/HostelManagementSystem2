package com.example.hostelmanagementsystem.repository;

import com.example.hostelmanagementsystem.model.LoginRequest;
import com.example.hostelmanagementsystem.model.LoginResponse;
import com.example.hostelmanagementsystem.network.ApiClient;
import com.example.hostelmanagementsystem.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;

public class AuthRepository {
    private ApiService apiService;

    public AuthRepository(android.content.Context context) {
        apiService = ApiClient.getClient(context).create(ApiService.class);
    }

    public void login(String email, String password, Callback<LoginResponse> callback) {
        apiService.login(new LoginRequest(email, password)).enqueue(callback);
    }
}

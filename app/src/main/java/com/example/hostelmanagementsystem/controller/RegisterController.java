package com.example.hostelmanagementsystem.controller;

import com.example.hostelmanagementsystem.model.RegisterRequest;
import com.example.hostelmanagementsystem.model.RegisterResponse;
import com.example.hostelmanagementsystem.network.ApiClient;
import com.example.hostelmanagementsystem.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterController {
    private ApiService apiService;
    private RegisterView view;

    public interface RegisterView {
        void onRegisterSuccess(RegisterResponse response);
        void onRegisterError(String message);
    }

    public RegisterController(RegisterView view, android.content.Context context) {
        this.view = view;
        this.apiService = ApiClient.getClient(context).create(ApiService.class);
    }

    public void register(String name, String email, String password) {
        RegisterRequest request = new RegisterRequest(name, email, password, password);
        apiService.register(request).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    view.onRegisterSuccess(response.body());
                } else {
                    view.onRegisterError("Registration failed");
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                view.onRegisterError(t.getMessage());
            }
        });
    }
}

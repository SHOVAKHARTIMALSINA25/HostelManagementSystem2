package com.example.hostelmanagementsystem.controller;

import com.example.hostelmanagementsystem.model.LoginResponse;
import com.example.hostelmanagementsystem.repository.AuthRepository;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthController {
    private AuthRepository authRepository;
    private LoginView view;

    public interface LoginView {
        void onLoginSuccess(LoginResponse response);
        void onLoginError(String message);
        void showLoading();
        void hideLoading();
    }

    public AuthController(LoginView view, android.content.Context context) {
        this.view = view;
        this.authRepository = new AuthRepository(context);
    }

    public void login(String email, String password) {
        view.showLoading();
        authRepository.login(email, password, new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                view.hideLoading();
                if (response.isSuccessful() && response.body() != null) {
                    view.onLoginSuccess(response.body());
                } else {
                    view.onLoginError("Invalid credentials or server error");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                view.hideLoading();
                view.onLoginError(t.getMessage());
            }
        });
    }
}

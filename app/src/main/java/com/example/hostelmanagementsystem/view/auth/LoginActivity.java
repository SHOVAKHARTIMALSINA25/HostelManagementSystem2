package com.example.hostelmanagementsystem.view.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.controller.AuthController;
import com.example.hostelmanagementsystem.databinding.ActivityLoginBinding;
import com.example.hostelmanagementsystem.model.LoginResponse;

public class LoginActivity extends AppCompatActivity implements AuthController.LoginView {

    private ActivityLoginBinding binding;
    private AuthController authController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authController = new AuthController(this, this);

        binding.btnLogin.setOnClickListener(v -> {

            String email = binding.loginUsername.getText().toString().trim();
            String password = binding.loginPassword.getText().toString().trim();

            if (email.isEmpty()) {
                binding.loginUsername.setError("Enter Email");
                return;
            }

            if (password.isEmpty()) {
                binding.loginPassword.setError("Enter Password");
                return;
            }

            authController.login(email, password);
        });

        binding.tvRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class))
        );
    }

    @Override
    public void onLoginSuccess(LoginResponse loginResponse) {

        Toast.makeText(
                this,
                "Login Successful",
                Toast.LENGTH_LONG
        ).show();
    }

    @Override
    public void onLoginError(String message) {

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }

    @Override
    public void showLoading() {

    }

    @Override
    public void hideLoading() {

    }
}
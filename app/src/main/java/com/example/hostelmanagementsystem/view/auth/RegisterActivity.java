package com.example.hostelmanagementsystem.view.auth;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.controller.RegisterController;
import com.example.hostelmanagementsystem.databinding.ActivityRegisterBinding;
import com.example.hostelmanagementsystem.model.RegisterResponse;

public class RegisterActivity extends AppCompatActivity implements RegisterController.RegisterView {

    private ActivityRegisterBinding binding;
    private RegisterController registerController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        registerController = new RegisterController(this, this);

        binding.btnRegister.setOnClickListener(v -> {
            String name = binding.regFullName.getText().toString().trim();
            String email = binding.regEmail.getText().toString().trim();
            String pass = binding.regPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            registerController.register(name, email, pass);
        });

        binding.btnGoogleSignup.setOnClickListener(v -> {
            Toast.makeText(this, "Connecting to Google...", Toast.LENGTH_SHORT).show();
            // Google Sign-In logic would go here
        });

        binding.tvLogin.setOnClickListener(v -> finish());
    }

    @Override
    public void onRegisterSuccess(RegisterResponse response) {
        Toast.makeText(this, "Registration Successful: " + response.getMessage(), Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void onRegisterError(String message) {
        Toast.makeText(this, "Error: " + message, Toast.LENGTH_SHORT).show();
    }
}

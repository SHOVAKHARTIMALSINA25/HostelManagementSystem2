package com.example.hostelmanagementsystem.view.guest;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.databinding.ActivityProfileBinding;
import com.example.hostelmanagementsystem.utils.SharedPrefManager;
import com.example.hostelmanagementsystem.view.auth.LoginActivity;

public class ProfileActivity extends AppCompatActivity {

    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Show real data from session
        String role = SharedPrefManager.getInstance(this).getUserRole();
        binding.tvProfileRole.setText(role != null ? role.toUpperCase() : "GUEST");
        
        // Mocking name/email for now as they aren't fully stored in SharedPref yet, 
        // but it's ready for real data.
        binding.tvProfileName.setText("Rajesh Kumar");
        binding.tvProfileEmail.setText("rajesh@example.com");

        binding.btnLogout.setOnClickListener(v -> {
            SharedPrefManager.getInstance(this).logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

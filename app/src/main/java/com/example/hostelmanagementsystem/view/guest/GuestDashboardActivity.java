package com.example.hostelmanagementsystem.view.guest;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.R;
import com.example.hostelmanagementsystem.databinding.ActivityGuestDashboardBinding;

public class GuestDashboardActivity extends AppCompatActivity {

    private ActivityGuestDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGuestDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSearch.setOnClickListener(v -> navigateTo(SearchHostelActivity.class));
        binding.btnBookings.setOnClickListener(v -> navigateTo(MyBookingsActivity.class));
        binding.btnMessages.setOnClickListener(v -> navigateTo(ChatActivity.class));
        binding.btnProfile.setOnClickListener(v -> navigateTo(ProfileActivity.class));
        binding.btnGuestComplaints.setOnClickListener(v -> navigateTo(ComplaintActivity.class));

        // Mock Dynamic Greeting
        binding.tvGuestGreeting.setText("Namaste, Guest User");

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            if (id == R.id.nav_search) {
                navigateTo(SearchHostelActivity.class);
                return true;
            }
            if (id == R.id.nav_bookings) {
                navigateTo(MyBookingsActivity.class);
                return true;
            }
            if (id == R.id.nav_profile) {
                navigateTo(ProfileActivity.class);
                return true;
            }
            return false;
        });
    }

    private void navigateTo(Class<?> targetActivity) {
        startActivity(new Intent(this, targetActivity));
    }
}

package com.example.hostelmanagementsystem.view.owner;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.databinding.ActivityOwnerDashboardBinding;

public class OwnerDashboardActivity extends AppCompatActivity {

    private ActivityOwnerDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOwnerDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupClickListeners();
    }

    private void setupClickListeners() {
        binding.btnNotices.setOnClickListener(v -> navigateTo(NoticeActivity.class));
        binding.btnRooms.setOnClickListener(v -> navigateTo(RoomManagementActivity.class));
        binding.btnRequests.setOnClickListener(v -> navigateTo(BookingRequestsActivity.class));
        binding.btnCheckIn.setOnClickListener(v -> navigateTo(CheckInGuestActivity.class));
        binding.btnComplaints.setOnClickListener(v -> navigateTo(ComplaintsActivity.class));
        binding.btnPayments.setOnClickListener(v -> navigateTo(FeeManagementActivity.class));
        binding.btnMessages.setOnClickListener(v -> navigateTo(MessagesActivity.class));
        binding.btnMessages.setOnClickListener(v -> navigateTo(MessagesActivity.class));

        binding.cardRevenue.setOnClickListener(v -> navigateTo(FeeManagementActivity.class));
        
        binding.cardActiveGuests.setOnClickListener(v -> navigateTo(GuestListActivity.class));
        binding.cardHistory.setOnClickListener(v -> navigateTo(GuestHistoryActivity.class));

        binding.btnLogoutOwner.setOnClickListener(v -> {
            com.example.hostelmanagementsystem.utils.SharedPrefManager.getInstance(this).logout();
            Intent intent = new Intent(this, com.example.hostelmanagementsystem.view.auth.LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(com.example.hostelmanagementsystem.R.id.nav_owner_home);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == com.example.hostelmanagementsystem.R.id.nav_owner_home) return true;
            if (id == com.example.hostelmanagementsystem.R.id.nav_owner_requests) {
                navigateTo(BookingRequestsActivity.class);
                return true;
            }
            if (id == com.example.hostelmanagementsystem.R.id.nav_owner_guests) {
                navigateTo(GuestListActivity.class);
                return true;
            }
            return false;
        });
    }

    private void navigateTo(Class<?> targetActivity) {
        startActivity(new Intent(this, targetActivity));
    }
}

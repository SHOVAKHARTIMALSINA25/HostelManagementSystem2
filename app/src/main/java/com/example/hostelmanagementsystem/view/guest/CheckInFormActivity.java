package com.example.hostelmanagementsystem.view.guest;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelmanagementsystem.databinding.ActivityCheckInFormBinding;
import com.example.hostelmanagementsystem.model.Booking;
import java.util.Calendar;

public class CheckInFormActivity extends AppCompatActivity {
    private ActivityCheckInFormBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckInFormBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        binding.btnSubmitCheckIn.setOnClickListener(v -> {
            Calendar selected = Calendar.getInstance();
            selected.set(binding.dpCheckInDate.getYear(), binding.dpCheckInDate.getMonth(), binding.dpCheckInDate.getDayOfMonth());

            if (!Booking.isDateValid(selected)) {
                Toast.makeText(this, "Please select a date within 1 week", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Form Submitted! Please arrive within 1 week or request will expire.", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@androidx.annotation.NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

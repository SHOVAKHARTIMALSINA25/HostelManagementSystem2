package com.example.hostelmanagementsystem.view.guest;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelmanagementsystem.R;
import com.google.android.material.button.MaterialButton;

public class HostelDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hostel_details);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvName = findViewById(R.id.tvHostelDetailName);
        MaterialButton btnBookNow = findViewById(R.id.btnBookNow);

        String hostelName = getIntent().getStringExtra("HOSTEL_NAME");
        tvName.setText(hostelName);

        btnBookNow.setOnClickListener(v -> {
            Toast.makeText(this, "Booking request sent for: " + hostelName, Toast.LENGTH_SHORT).show();
            finish();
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

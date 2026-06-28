package com.example.hostelmanagementsystem.view.guest;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.hostelmanagementsystem.controller.ComplaintController;
import com.example.hostelmanagementsystem.databinding.ActivityGuestComplaintBinding;
import com.example.hostelmanagementsystem.model.Complaint;
import java.util.List;

public class ComplaintActivity extends AppCompatActivity implements ComplaintController.ComplaintView {

    private ActivityGuestComplaintBinding binding;
    private ComplaintController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGuestComplaintBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        controller = new ComplaintController(this, this);

        binding.btnSubmitComplaint.setOnClickListener(v -> {
            String subject = binding.etComplaintSubject.getText().toString().trim();
            String desc = binding.etComplaintDescription.getText().toString().trim();

            if (subject.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            controller.sendComplaint(subject, desc);
        });

        binding.rvGuestComplaints.setLayoutManager(new LinearLayoutManager(this));
        controller.loadComplaints();
    }

    @Override
    public void onComplaintsLoaded(List<Complaint> complaints) {
        Toast.makeText(this, "Complaints loaded: " + complaints.size(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onComplaintSent() {
        Toast.makeText(this, "Complaint Submitted Successfully!", Toast.LENGTH_SHORT).show();
        binding.etComplaintSubject.setText("");
        binding.etComplaintDescription.setText("");
        controller.loadComplaints();
    }

    @Override
    public void onError(String message) {
        Toast.makeText(this, "API Error: " + message, Toast.LENGTH_SHORT).show();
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

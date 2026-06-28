package com.example.hostelmanagementsystem.view.owner;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.hostelmanagementsystem.R;
import com.example.hostelmanagementsystem.databinding.ActivityNoticeBinding;
import com.example.hostelmanagementsystem.view.adapters.NoticeAdapter;

import java.util.ArrayList;
import java.util.List;

public class NoticeActivity extends AppCompatActivity {

    private ActivityNoticeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNoticeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Notices");
        }

        binding.btnAddNewNotice.setOnClickListener(v -> showAddNoticeDialog());
        setupRecyclerView();
    }

    private void setupRecyclerView() {
        List<NoticeAdapter.Notice> notices = new ArrayList<>();
        notices.add(new NoticeAdapter.Notice("Rent Payment Due", "Please pay your monthly rent by the 5th.", "2026-06-01", "High", 45));
        notices.add(new NoticeAdapter.Notice("Maintenance Work", "Water supply will be interrupted tomorrow.", "2026-06-05", "Normal", 32));
        
        binding.rvNoticesThreadList.setLayoutManager(new LinearLayoutManager(this));
        binding.rvNoticesThreadList.setAdapter(new NoticeAdapter(notices));
    }

    private void showAddNoticeDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Notice");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_notice, null);
        EditText etTitle = view.findViewById(R.id.etNoticeTitle);
        EditText etContent = view.findViewById(R.id.etNoticeContent);

        builder.setView(view);
        builder.setPositiveButton("Publish", (dialog, which) -> {
            String title = etTitle.getText().toString();
            String content = etContent.getText().toString();
            if (!title.isEmpty() && !content.isEmpty()) {
                Toast.makeText(this, "Notice Published Successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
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

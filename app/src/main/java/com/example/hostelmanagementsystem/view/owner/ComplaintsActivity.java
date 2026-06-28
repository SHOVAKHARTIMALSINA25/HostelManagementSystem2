package com.example.hostelmanagementsystem.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelmanagementsystem.R;
import com.example.hostelmanagementsystem.controller.ComplaintController;
import com.example.hostelmanagementsystem.model.Complaint;

import java.util.ArrayList;
import java.util.List;

public class ComplaintsActivity extends AppCompatActivity implements ComplaintController.ComplaintView {

    private final List<Complaint> masterDataList = new ArrayList<>();
    private final List<Complaint> filteredDataList = new ArrayList<>();
    private ComplaintAdapter adapter;
    private ComplaintController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaints);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Guest Complaints");
            }
        }

        controller = new ComplaintController(this, this);

        RecyclerView rvComplaints = findViewById(R.id.rvComplaintsLists);
        if (rvComplaints != null) {
            rvComplaints.setLayoutManager(new LinearLayoutManager(this));
            adapter = new ComplaintAdapter(filteredDataList);
            rvComplaints.setAdapter(adapter);
        }

        findViewById(R.id.btnFilterAll).setOnClickListener(v -> filterDataset("all"));
        findViewById(R.id.btnFilterPending).setOnClickListener(v -> filterDataset("Pending"));
        findViewById(R.id.btnFilterResolved).setOnClickListener(v -> filterDataset("Resolved"));

        controller.loadComplaints();
    }

    @Override
    public void onComplaintsLoaded(List<Complaint> complaints) {
        masterDataList.clear();
        masterDataList.addAll(complaints);
        filterDataset("all");
    }

    @Override
    public void onComplaintSent() {}

    @Override
    public void onError(String message) {
        Toast.makeText(this, "API Error: " + message, Toast.LENGTH_SHORT).show();
    }

    private void filterDataset(String criteria) {
        filteredDataList.clear();
        for (Complaint item : masterDataList) {
            if (criteria.equalsIgnoreCase("all") || item.getStatus().equalsIgnoreCase(criteria)) {
                filteredDataList.add(item);
            }
        }
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ComplaintVH> {
        private final List<Complaint> localList;
        ComplaintAdapter(List<Complaint> list) { this.localList = list; }

        @NonNull
        @Override
        public ComplaintVH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
            View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_complaint_row, p, false);
            return new ComplaintVH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ComplaintVH h, int pos) {
            Complaint m = localList.get(pos);
            h.title.setText(m.getSubject());
            h.user.setText("Resident - Date: " + m.getDate());
            h.desc.setText(m.getDescription());
            h.priority.setText("NORMAL");
            h.cat.setText("Maintenance");
            h.status.setText(m.getStatus().toUpperCase());
        }

        @Override
        public int getItemCount() { return localList.size(); }

        class ComplaintVH extends RecyclerView.ViewHolder {
            TextView title, user, desc, priority, cat, status;
            ComplaintVH(View v) {
                super(v);
                title = v.findViewById(R.id.tvComplaintTitle);
                user = v.findViewById(R.id.tvComplaintUserMeta);
                desc = v.findViewById(R.id.tvComplaintDescription);
                priority = v.findViewById(R.id.badgePriority);
                cat = v.findViewById(R.id.badgeCategory);
                status = v.findViewById(R.id.badgeStatus);
            }
        }
    }
}

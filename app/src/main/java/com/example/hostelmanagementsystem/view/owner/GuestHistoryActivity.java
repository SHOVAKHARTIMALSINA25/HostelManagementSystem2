package com.example.hostelmanagementsystem.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelmanagementsystem.R;
import java.util.ArrayList;
import java.util.List;

public class GuestHistoryActivity extends AppCompatActivity {

    public static class HistoryModel {
        public String name, arrival, checkout, room, status;
        public HistoryModel(String name, String arrival, String checkout, String room, String status) {
            this.name = name; this.arrival = arrival; this.checkout = checkout;
            this.room = room; this.status = status;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guest_history);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Guest History");
        }

        RecyclerView rv = findViewById(R.id.rvGuestHistory);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<HistoryModel> history = new ArrayList<>();
        history.add(new HistoryModel("Rahul Kumar", "2025-01-10", "2025-06-10", "Room 101", "Completed"));
        history.add(new HistoryModel("Amit Patel", "2024-12-05", "2025-05-05", "Room 102", "Pending Clearance"));

        rv.setAdapter(new HistoryAdapter(history));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.VH> {
        private final List<HistoryModel> list;
        HistoryAdapter(List<HistoryModel> list) { this.list = list; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
            View v = LayoutInflater.from(p.getContext()).inflate(android.R.layout.simple_list_item_2, p, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int pos) {
            HistoryModel m = list.get(pos);
            h.t1.setText(m.name + " (" + m.room + ")");
            h.t2.setText("In: " + m.arrival + " | Out: " + m.checkout + " | " + m.status);
            h.t1.setTextColor(0xFFFFFFFF);
            h.t2.setTextColor(0xFFB0BEC5);
        }

        @Override
        public int getItemCount() { return list.size(); }

        class VH extends RecyclerView.ViewHolder {
            TextView t1, t2;
            VH(View v) { super(v); t1 = v.findViewById(android.R.id.text1); t2 = v.findViewById(android.R.id.text2); }
        }
    }
}

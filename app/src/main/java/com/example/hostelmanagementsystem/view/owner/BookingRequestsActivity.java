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
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class BookingRequestsActivity extends AppCompatActivity {

    public static class BookingRequest {
        public String name, phone, email, moveInDate, duration, requestedOn;
        public boolean isPreviousGuest;

        public BookingRequest(String name, String phone, String email, String moveInDate, String duration, String requestedOn, boolean isPreviousGuest) {
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.moveInDate = moveInDate;
            this.duration = duration;
            this.requestedOn = requestedOn;
            this.isPreviousGuest = isPreviousGuest;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_requests);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Booking Requests");
            }
        }

        RecyclerView rv = findViewById(R.id.rvBookingRequests);
        if (rv != null) {
            rv.setLayoutManager(new LinearLayoutManager(this));
        }

        List<BookingRequest> list = new ArrayList<>();
        list.add(new BookingRequest("Rahul Kumar", "+91 98765 43210", "rahul@gmail.com", "2026-06-15", "12 months", "2026-05-01", true));
        list.add(new BookingRequest("Priya Sharma", "+91 88765 11223", "priya@gmail.com", "2026-06-20", "6 months", "2026-05-02", false));
        list.add(new BookingRequest("Amit Patel", "+91 77765 55667", "amit@gmail.com", "2026-06-10", "12 months", "2026-05-03", true));

        if (rv != null) {
            rv.setAdapter(new BookingAdapter(list));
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

    private class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.VH> {
        private final List<BookingRequest> data;

        BookingAdapter(List<BookingRequest> data) {
            this.data = data;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
            return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_booking_request, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int pos) {
            BookingRequest req = data.get(pos);
            h.name.setText(req.name);
            h.phone.setText(req.phone);
            h.email.setText(req.email);
            h.moveIn.setText("Move-in: " + req.moveInDate);
            h.duration.setText("Duration: " + req.duration);
            h.requested.setText("Requested on: " + req.requestedOn);

            h.previousGuest.setVisibility(req.isPreviousGuest ? View.VISIBLE : View.GONE);

            h.approve.setOnClickListener(v -> {
                Toast.makeText(BookingRequestsActivity.this, "Pre-booking Validated: Welcome message sent to " + req.name, Toast.LENGTH_LONG).show();
            });
            h.reject.setOnClickListener(v -> Toast.makeText(BookingRequestsActivity.this, "Rejected: " + req.name, Toast.LENGTH_SHORT).show());
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        class VH extends RecyclerView.ViewHolder {
            TextView name, phone, email, moveIn, duration, requested, previousGuest;
            MaterialButton approve, reject;

            VH(View v) {
                super(v);
                name = v.findViewById(R.id.tvGuestName);
                phone = v.findViewById(R.id.tvPhone);
                email = v.findViewById(R.id.tvEmail);
                moveIn = v.findViewById(R.id.tvMoveInDate);
                duration = v.findViewById(R.id.tvDuration);
                requested = v.findViewById(R.id.tvRequestedOn);
                previousGuest = v.findViewById(R.id.tvPreviousGuestTag);
                approve = v.findViewById(R.id.btnApprove);
                reject = v.findViewById(R.id.btnReject);
            }
        }
    }
}

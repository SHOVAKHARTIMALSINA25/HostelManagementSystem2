package com.example.hostelmanagementsystem.view.owner;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelmanagementsystem.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class CheckInGuestActivity extends AppCompatActivity {

    public static class GuestRoomModel {
        public String roomNumber;
        public String roomDesc;

        public GuestRoomModel(String roomNumber, String roomDesc) {
            this.roomNumber = roomNumber;
            this.roomDesc = roomDesc;
        }
    }

    private TextInputEditText etGuestName, etGuestEmail, etGuestPhone, etGuestIdCard, etAdvancePayment;
    private int selectedRoomPos = -1;
    private final List<GuestRoomModel> roomList = new ArrayList<>(); // Warning Fixed: Converted to final local field initialization tracking

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_in_guest);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        etGuestName = findViewById(R.id.etGuestName);
        etGuestEmail = findViewById(R.id.etGuestEmail);
        etGuestPhone = findViewById(R.id.etGuestPhone);
        etGuestIdCard = findViewById(R.id.etGuestIdCard);
        etAdvancePayment = findViewById(R.id.etAdvancePayment);

        RecyclerView rvGuestRoomList = findViewById(R.id.rvGuestRoomList);
        MaterialButton btnUpload = findViewById(R.id.btnGuestUploadId);
        MaterialButton btnConfirm = findViewById(R.id.btnConfirmCheckInGuest);

        if (rvGuestRoomList != null) {
            rvGuestRoomList.setLayoutManager(new LinearLayoutManager(this));
        }

        roomList.add(new GuestRoomModel("Room 101", "1st Floor - Double Sharing"));
        roomList.add(new GuestRoomModel("Room 102", "1st Floor - Double Sharing"));
        roomList.add(new GuestRoomModel("Room 201", "2nd Floor - Double Sharing"));
        roomList.add(new GuestRoomModel("Room 202", "2nd Floor - Single Occupancy"));
        roomList.add(new GuestRoomModel("Room 301", "3rd Floor - Triple Sharing"));

        GuestRoomAdapter adapter = new GuestRoomAdapter(roomList);
        if (rvGuestRoomList != null) {
            rvGuestRoomList.setAdapter(adapter);
        }

        if (btnUpload != null) {
            btnUpload.setOnClickListener(v ->
                    Toast.makeText(this, "Opening Camera to upload ID...", Toast.LENGTH_SHORT).show()
            );
        }

        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(v -> validateGuestCheckIn());
        }
    }

    private void validateGuestCheckIn() {
        String name = etGuestName.getText() != null ? etGuestName.getText().toString().trim() : "";
        String email = etGuestEmail.getText() != null ? etGuestEmail.getText().toString().trim() : "";
        String phone = etGuestPhone.getText() != null ? etGuestPhone.getText().toString().trim() : "";
        String idNo = etGuestIdCard.getText() != null ? etGuestIdCard.getText().toString().trim() : "";

        // Warning Fixed: Email and Phone are now accessed and validated properly
        if (TextUtils.isEmpty(name)) {
            etGuestName.setError("Guest name is required");
            return;
        }
        if (!TextUtils.isEmpty(email) && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etGuestEmail.setError("Provide valid email");
            return;
        }
        if (TextUtils.isEmpty(phone)) {
            etGuestPhone.setError("Phone number required");
            return;
        }
        if (TextUtils.isEmpty(idNo)) {
            etGuestIdCard.setError("ID card number is required");
            return;
        }
        if (selectedRoomPos == -1) {
            Toast.makeText(this, "Please select a room to assign", Toast.LENGTH_SHORT).show();
            return;
        }

        GuestRoomModel selectedRoom = roomList.get(selectedRoomPos);
        Toast.makeText(this, "Guest " + name + " (" + phone + ") checked into " + selectedRoom.roomNumber, Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private class GuestRoomAdapter extends RecyclerView.Adapter<GuestRoomAdapter.GuestRoomVH> {
        private final List<GuestRoomModel> items;

        GuestRoomAdapter(List<GuestRoomModel> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public GuestRoomVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_select, parent, false);
            return new GuestRoomVH(view);
        }

        @Override
        public void onBindViewHolder(@NonNull GuestRoomVH holder, int position) {
            GuestRoomModel model = items.get(position);
            holder.tvNo.setText(model.roomNumber);
            holder.tvDesc.setText(model.roomDesc);

            // Error Fixed: Hardcoded clean colors used instead of missing 'cardview_dark_background' resource reference
            if (selectedRoomPos == position) {
                holder.root.setBackgroundColor(Color.parseColor("#3D7EFF"));
            } else {
                holder.root.setBackgroundColor(Color.parseColor("#162235"));
            }

            holder.root.setOnClickListener(v -> {
                int previousSelected = selectedRoomPos;
                selectedRoomPos = holder.getBindingAdapterPosition(); // Deprecated Warning Fixed: getBindingAdapterPosition() used
                notifyItemChanged(previousSelected);
                notifyItemChanged(selectedRoomPos);
            });
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        class GuestRoomVH extends RecyclerView.ViewHolder {
            TextView tvNo, tvDesc;
            LinearLayout root;

            GuestRoomVH(View v) {
                super(v);
                tvNo = v.findViewById(R.id.tvRoomNo);
                tvDesc = v.findViewById(R.id.tvRoomDetails);
                root = v.findViewById(R.id.layoutRoomRoot);
            }
        }
    }
}

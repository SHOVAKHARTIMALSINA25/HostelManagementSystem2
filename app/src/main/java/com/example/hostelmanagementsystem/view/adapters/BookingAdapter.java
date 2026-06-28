package com.example.hostelmanagementsystem.view.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelmanagementsystem.R;
import com.example.hostelmanagementsystem.model.Booking;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {
    private List<Booking> list;

    public BookingAdapter(List<Booking> list) { this.list = list; }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking b = list.get(position);
        holder.name.setText(b.getHostelName());
        holder.status.setText(b.getStatus());
        holder.date.setText(b.getBookingDate());
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, status, date;
        public ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.tvHostelName);
            status = v.findViewById(R.id.tvStatus);
            date = v.findViewById(R.id.tvDate);
        }
    }
}

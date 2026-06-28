package com.example.hostelmanagementsystem.view.adapters;

import android.content.Intent;
import com.example.hostelmanagementsystem.view.guest.HostelDetailsActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HostelAdapter extends RecyclerView.Adapter<HostelAdapter.ViewHolder> {
    private final List<String> hostelList;
    private final List<String> fullList;

    public HostelAdapter(@NonNull List<String> hostelList) {
        this.hostelList = new ArrayList<>(hostelList);
        this.fullList = new ArrayList<>(hostelList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final String name = hostelList.get(position);
        holder.textView.setText(name);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), HostelDetailsActivity.class);
            intent.putExtra("HOSTEL_NAME", name);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return hostelList.size();
    }

    public void filter(String query) {
        int oldSize = hostelList.size();
        hostelList.clear();
        if (query.isEmpty()) {
            hostelList.addAll(fullList);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            for (String item : fullList) {
                if (item.toLowerCase().contains(lowerCaseQuery)) {
                    hostelList.add(item);
                }
            }
        }
        notifyItemRangeChanged(0, Math.max(oldSize, hostelList.size()));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView textView;
        public ViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
            textView.setTextColor(0xFFFFFFFF);
        }
    }
}

package com.example.hostelmanagementsystem.view.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelmanagementsystem.R;
import java.util.List;

public class NoticeAdapter extends RecyclerView.Adapter<NoticeAdapter.ViewHolder> {

    public static class Notice {
        public String title, content, date, priority;
        public int views;
        public Notice(String title, String content, String date, String priority, int views) {
            this.title = title; this.content = content; this.date = date; this.priority = priority; this.views = views;
        }
    }

    private List<Notice> list;

    public NoticeAdapter(List<Notice> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notice_row, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Notice n = list.get(position);
        holder.title.setText(n.title);
        holder.content.setText(n.content);
        holder.date.setText("📅 " + n.date);
        holder.views.setText("👁️ " + n.views + " views");
        holder.priority.setText(n.priority);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, content, date, views, priority;
        public ViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.tvNoticeHeaderTitle);
            content = v.findViewById(R.id.tvNoticeContentDescription);
            date = v.findViewById(R.id.tvNoticeTimestampMeta);
            views = v.findViewById(R.id.tvNoticeViewerMetric);
            priority = v.findViewById(R.id.badgeNoticePriority);
        }
    }
}

package com.example.hostelmanagementsystem.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelmanagementsystem.R;
import java.util.ArrayList;
import java.util.List;

public class MessagesActivity extends AppCompatActivity {

    public static class MessageModel {
        public String sender, lastMsg, room, timestamp;
        public int unreadCount;
        public boolean isActive;

        public MessageModel(String sender, String lastMsg, String room, String timestamp, int unreadCount, boolean isActive) {
            this.sender = sender; this.lastMsg = lastMsg; this.room = room;
            this.timestamp = timestamp; this.unreadCount = unreadCount; this.isActive = isActive;
        }
    }

    private final List<MessageModel> conversationsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messages);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Injecting the exact structured screenshots parameters data layer
        conversationsList.add(new MessageModel("Rahul Kumar", "Thank you for the quick response!", "Room 101", "10:45 AM", 0, true));
        conversationsList.add(new MessageModel("Priya Sharma", "When will the maintenance be done?", "Room 201", "9:30 AM", 2, true));
        conversationsList.add(new MessageModel("Amit Patel", "I have a question about the fees", "Room 102", "Yesterday", 1, true));
        conversationsList.add(new MessageModel("Sneha Reddy", "Okay, I understand", "Room 202", "Yesterday", 0, true));
        conversationsList.add(new MessageModel("Karthik Iyer", "Is there a room available?", "Room 301", "2 days ago", 0, false));

        RecyclerView rvMessages = findViewById(R.id.rvMessagesThreadList);
        if (rvMessages != null) {
            rvMessages.setLayoutManager(new LinearLayoutManager(this));
            rvMessages.setAdapter(new MessageAdapter(conversationsList));
        }
    }

    private class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageVH> {
        private final List<MessageModel> list;
        MessageAdapter(List<MessageModel> list) { this.list = list; }

        @NonNull
        @Override
        public MessageVH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
            View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_message_row, p, false);
            return new MessageVH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull MessageVH h, int pos) {
            MessageModel m = list.get(pos);
            h.sender.setText(m.sender);
            h.preview.setText(m.lastMsg);
            h.room.setText(m.room);
            h.time.setText(m.timestamp);

            // Active dot runtime toggling matrix
            h.activeDot.setVisibility(m.isActive ? View.VISIBLE : View.GONE);

            // Unread Badge conditional handling engine
            if (m.unreadCount > 0) {
                h.badgeFrame.setVisibility(View.VISIBLE);
                h.badgeCount.setText(String.valueOf(m.unreadCount));
            } else {
                h.badgeFrame.setVisibility(View.GONE);
            }

            h.itemView.setOnClickListener(v -> {
                android.content.Intent intent = new android.content.Intent(v.getContext(), com.example.hostelmanagementsystem.view.guest.ChatActivity.class);
                intent.putExtra("SENDER_NAME", m.sender);
                v.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return list.size(); }

        class MessageVH extends RecyclerView.ViewHolder {
            TextView sender, preview, room, time, badgeCount;
            View activeDot, badgeFrame;

            MessageVH(View v) {
                super(v);
                sender = v.findViewById(R.id.tvMsgSenderName);
                preview = v.findViewById(R.id.tvMsgLatestPreview);
                room = v.findViewById(R.id.tvMsgUserRoom);
                time = v.findViewById(R.id.tvMsgTimestamp);
                badgeCount = v.findViewById(R.id.tvMsgBadgeCount);
                activeDot = v.findViewById(R.id.viewActiveDot);
                badgeFrame = v.findViewById(R.id.frameBadgeContainer);
            }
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
}

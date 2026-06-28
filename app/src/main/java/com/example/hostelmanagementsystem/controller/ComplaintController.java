package com.example.hostelmanagementsystem.controller;

import android.content.Context;
import com.example.hostelmanagementsystem.model.Complaint;
import com.example.hostelmanagementsystem.network.ApiClient;
import com.example.hostelmanagementsystem.network.ApiService;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ComplaintController {
    private ApiService apiService;
    private ComplaintView view;

    public interface ComplaintView {
        void onComplaintsLoaded(List<Complaint> complaints);
        void onComplaintSent();
        void onError(String message);
    }

    public ComplaintController(ComplaintView view, Context context) {
        this.view = view;
        this.apiService = ApiClient.getClient(context).create(ApiService.class);
    }

    public void loadComplaints() {
        apiService.getComplaints().enqueue(new Callback<List<Complaint>>() {
            @Override
            public void onResponse(Call<List<Complaint>> call, Response<List<Complaint>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    view.onComplaintsLoaded(response.body());
                } else {
                    view.onError("Failed to load complaints");
                }
            }

            @Override
            public void onFailure(Call<List<Complaint>> call, Throwable t) {
                view.onError(t.getMessage());
            }
        });
    }

    public void sendComplaint(String subject, String description) {
        Complaint complaint = new Complaint(subject, description, "Pending", "2026-06-25");
        apiService.sendComplaint(complaint).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    view.onComplaintSent();
                } else {
                    view.onError("Failed to send complaint");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                view.onError(t.getMessage());
            }
        });
    }
}

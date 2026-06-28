package com.example.hostelmanagementsystem.controller;

import android.content.Context;
import android.widget.Toast;
import com.example.hostelmanagementsystem.network.ApiClient;
import com.example.hostelmanagementsystem.network.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentController {
    private ApiService apiService;
    private Context context;

    public PaymentController(Context context) {
        this.context = context;
        this.apiService = ApiClient.getClient(context).create(ApiService.class);
    }

    public void sendPaymentReminder(int guestId, String remark) {
        // This would call an API to send a notification/message to the guest
        // For now, simulate the success
        Toast.makeText(context, "Remark: '" + remark + "' sent to Guest ID " + guestId, Toast.LENGTH_LONG).show();
    }
}

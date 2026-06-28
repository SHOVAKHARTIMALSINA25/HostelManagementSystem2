package com.example.hostelmanagementsystem.view.auth;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelmanagementsystem.R;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        android.widget.ImageView logo = findViewById(R.id.ivSplashLogo);
        android.view.animation.Animation zoomAnim = android.view.animation.AnimationUtils.loadAnimation(this, R.anim.splash_zoom);
        logo.startAnimation(zoomAnim);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        }, 2500);
    }
}

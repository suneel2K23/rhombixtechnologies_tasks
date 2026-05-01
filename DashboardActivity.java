package com.example.collegealertapp;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

public class DashboardActivity extends AppCompatActivity {

    TextView tvUserName, tvLogout;
    EditText etAlertTitle, etAlertMsg;
    Button btnSendAlert, btnGoEvents;
    static final String CHANNEL_ID = "college_channel";
    int notifId = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvUserName   = findViewById(R.id.tvUserName);
        tvLogout     = findViewById(R.id.tvLogout);
        etAlertTitle = findViewById(R.id.etAlertTitle);
        etAlertMsg   = findViewById(R.id.etAlertMsg);
        btnSendAlert = findViewById(R.id.btnSendAlert);
        btnGoEvents  = findViewById(R.id.btnGoEvents);

        SharedPreferences prefs = getSharedPreferences("UserData", MODE_PRIVATE);
        String name = prefs.getString("name", "Student");
        tvUserName.setText(name);

        createNotificationChannel();
        askPermission();

        btnSendAlert.setOnClickListener(v -> {
            String title = etAlertTitle.getText().toString().trim();
            String msg   = etAlertMsg.getText().toString().trim();
            if (title.isEmpty() || msg.isEmpty()) {
                Toast.makeText(this, "Dono fields bharo!", Toast.LENGTH_SHORT).show();
                return;
            }
            sendNotification("📢 " + title, msg);
            etAlertTitle.setText("");
            etAlertMsg.setText("");
            Toast.makeText(this, "Alert bhej diya gaya! ✅", Toast.LENGTH_SHORT).show();
        });

        btnGoEvents.setOnClickListener(v ->
            startActivity(new Intent(this, EventsActivity.class)));

        tvLogout.setOnClickListener(v -> {
            prefs.edit().putBoolean("isLoggedIn", false).apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    void sendNotification(String title, String message) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(notifId++, builder.build());
    }

    void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CHANNEL_ID, "College Alerts", NotificationManager.IMPORTANCE_HIGH);
            getSystemService(NotificationManager.class).createNotificationChannel(ch);
        }
    }

    void askPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 100);
            }
        }
    }
}

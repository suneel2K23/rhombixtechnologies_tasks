package com.example.collegealertapp;

import android.app.NotificationManager;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;

public class EventsActivity extends AppCompatActivity {

    EditText etEventName, etEventDate;
    Button btnAddEvent;
    ListView lvEvents;
    TextView tvBackDash;
    ArrayList<String> eventList;
    ArrayAdapter<String> adapter;
    static final String CHANNEL_ID = "college_channel";
    int notifId = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        etEventName = findViewById(R.id.etEventName);
        etEventDate = findViewById(R.id.etEventDate);
        btnAddEvent = findViewById(R.id.btnAddEvent);
        lvEvents    = findViewById(R.id.lvEvents);
        tvBackDash  = findViewById(R.id.tvBackDash);

        eventList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, eventList);
        lvEvents.setAdapter(adapter);

        btnAddEvent.setOnClickListener(v -> {
            String name = etEventName.getText().toString().trim();
            String date = etEventDate.getText().toString().trim();

            if (name.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Event name aur date bharo!", Toast.LENGTH_SHORT).show();
                return;
            }

            eventList.add(0, "🎉 " + name + "\n📅 " + date);
            adapter.notifyDataSetChanged();
            sendEventNotification(name, date);
            etEventName.setText("");
            etEventDate.setText("");
            Toast.makeText(this, "Event add! Students ko notify kar diya ✅", Toast.LENGTH_SHORT).show();
        });

        tvBackDash.setOnClickListener(v -> finish());
    }

    void sendEventNotification(String name, String date) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("🎉 Campus Event: " + name)
                .setContentText("Date: " + date + " - Tayyar raho!")
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Event: " + name + "\nDate: " + date))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(notifId++, builder.build());
    }
}

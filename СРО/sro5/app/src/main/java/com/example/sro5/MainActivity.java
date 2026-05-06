package com.example.sro5;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private TextView statusTextView;
    private MyReceiver dynamicReceiver;
    private static final int PERMISSION_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusTextView = findViewById(R.id.statusTextView);
        Button startServiceBtn = findViewById(R.id.startServiceBtn);
        Button stopServiceBtn = findViewById(R.id.stopServiceBtn);
        Button sendBroadcastBtn = findViewById(R.id.sendBroadcastBtn);
        Button runThreadBtn = findViewById(R.id.runThreadBtn);

        checkPermissions();

        // 1. Service Management
        startServiceBtn.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, MyService.class);
            ContextCompat.startForegroundService(this, serviceIntent);
            statusTextView.setText("Status: Service Started");
        });

        stopServiceBtn.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, MyService.class);
            stopService(serviceIntent);
            statusTextView.setText("Status: Service Stopped");
        });

        // 2. Sending Broadcast
        sendBroadcastBtn.setOnClickListener(v -> {
            Intent intent = new Intent("com.example.sro5.CUSTOM_ACTION");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        });

        // 3. Threads & Handler
        runThreadBtn.setOnClickListener(v -> {
            statusTextView.setText("Status: Running Background Task...");
            Handler handler = new Handler(Looper.getMainLooper());
            
            new Thread(() -> {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                
                String result = "Task Completed!";
                handler.post(() -> statusTextView.setText("Status: " + result));
            }).start();
        });

        dynamicReceiver = new MyReceiver();
    }

    private void checkPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) 
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, 
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, PERMISSION_REQUEST_CODE);
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_BATTERY_LOW);
        filter.addAction("com.example.sro5.CUSTOM_ACTION");
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(dynamicReceiver, filter, Context.RECEIVER_EXPORTED);
        } else {
            registerReceiver(dynamicReceiver, filter);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (dynamicReceiver != null) {
            unregisterReceiver(dynamicReceiver);
        }
    }
}
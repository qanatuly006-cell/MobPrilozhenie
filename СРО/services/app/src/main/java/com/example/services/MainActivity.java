package com.example.services;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG_THREAD = "THREAD";
    private static final String CHANNEL_ID = "service_channel";
    private static final String ACTION_CUSTOM_BROADCAST = "com.example.services.ACTION_CUSTOM_BROADCAST";

    private TextView tvStatus;
    private ProgressBar progressBar;
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    private BoundService boundService;
    private boolean isBound = false;
    private MyReceiver myReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);
        progressBar = findViewById(R.id.progressBar);

        createNotificationChannel();

        // 1. Thread & 2. Handler
        findViewById(R.id.btnRunThread).setOnClickListener(v -> {
            new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    final int count = i;
                    Log.d(TAG_THREAD, "Count: " + count);
                    mainHandler.post(() -> {
                        progressBar.setProgress(count);
                        tvStatus.setText("Счёт в потоке: " + count);
                    });
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        });

        // 3. Service Lifecycle & 4. PendingIntent
        findViewById(R.id.btnStartService).setOnClickListener(v -> {
            Intent intent = new Intent(this, MyService.class);
            PendingIntent pi = createPendingResult(1, new Intent(), 0);
            intent.putExtra("pendingIntent", pi);
            startService(intent);
        });

        findViewById(R.id.btnStopService).setOnClickListener(v -> {
            stopService(new Intent(this, MyService.class));
        });

        // 5. Bound Service
        findViewById(R.id.btnBindService).setOnClickListener(v -> {
            Intent intent = new Intent(this, BoundService.class);
            bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE);
        });

        findViewById(R.id.btnGetBoundData).setOnClickListener(v -> {
            if (isBound && boundService != null) {
                String result = boundService.getResult();
                tvStatus.setText("Bound Service result: " + result);
            } else {
                Toast.makeText(this, "Service not bound", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnUnbindService).setOnClickListener(v -> {
            if (isBound) {
                unbindService(serviceConnection);
                isBound = false;
            }
        });

        // 6. Broadcast Receiver
        myReceiver = new MyReceiver();
        IntentFilter filter = new IntentFilter(ACTION_CUSTOM_BROADCAST);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(myReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(myReceiver, filter);
        }

        // Request notification permission for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Service Status Channel", NotificationManager.IMPORTANCE_LOW);
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private void showStatusNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Приложение в фоне")
                .setContentText("Сервис работает")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
                    manager.notify(2, builder.build());
                }
            } else {
                manager.notify(2, builder.build());
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Когда выходим из приложения (Activity уходит в фон)
        showStatusNotification();
    }

    private ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            BoundService.LocalBinder binder = (BoundService.LocalBinder) service;
            boundService = binder.getService();
            isBound = true;
            Toast.makeText(MainActivity.this, "Bound Service Connected", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
        }
    };

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && data != null) {
            String result = data.getStringExtra("result");
            tvStatus.setText("Результат от PendingIntent: " + result);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isBound) {
            unbindService(serviceConnection);
            isBound = false;
        }
        if (myReceiver != null) {
            unregisterReceiver(myReceiver);
        }
    }
}

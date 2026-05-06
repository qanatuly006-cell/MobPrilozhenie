package com.example.sro5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("com.example.sro5.CUSTOM_ACTION".equals(action)) {
            Toast.makeText(context, "Custom Broadcast Received!", Toast.LENGTH_SHORT).show();
        } else if (Intent.ACTION_BATTERY_LOW.equals(action)) {
            Toast.makeText(context, "Battery Low!", Toast.LENGTH_SHORT).show();
        }
    }
}
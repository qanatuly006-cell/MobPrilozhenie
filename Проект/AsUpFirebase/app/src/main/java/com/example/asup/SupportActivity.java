package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SupportActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_text_page);
        ((TextView)findViewById(R.id.titleTv)).setText("Поддержка");
        ((TextView)findViewById(R.id.bodyTv)).setText("Свяжитесь с поддержкой: support@asup.kz");
    }
}

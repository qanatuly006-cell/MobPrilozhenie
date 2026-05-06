package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_text_page);
        ((TextView)findViewById(R.id.titleTv)).setText("О нас");
        ((TextView)findViewById(R.id.bodyTv)).setText("AsUp — приложение для поиска ресторанов и кафе.");
    }
}

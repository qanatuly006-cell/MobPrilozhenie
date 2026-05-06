package com.example.labka34;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvSiteUrl = findViewById(R.id.tvSiteUrl);
        Button btnGoToSite = findViewById(R.id.btnGoToSite);

        btnGoToSite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = tvSiteUrl.getText().toString();
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(url));
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Ошибка: браузер не найден", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
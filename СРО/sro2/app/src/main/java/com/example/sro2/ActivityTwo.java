package com.example.sro2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityTwo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_two);

        TextView tvDisplayName = (TextView) findViewById(R.id.tvDisplayName);
        Button btnActThree = (Button) findViewById(R.id.btnActThree);


        String name = getIntent().getStringExtra("name");
        if (name != null && !name.isEmpty()) {
            tvDisplayName.setText("Привет, " + name + "!");
        }

        btnActThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityTwo.this, ActivityThree.class);
                startActivity(intent);
            }
        });
    }
}

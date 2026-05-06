package com.example.labka77;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

public class DialogActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialog);

        final RelativeLayout layout = findViewById(R.id.relativelayout);
        Button btn = findViewById(R.id.background_button);

        btn.setOnClickListener(v -> {
            final CharSequence[] items = {"Красный", "Жёлтый", "Зелёный"};
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Хотите поменять фон?");
            builder.setItems(items, (dialog, item) -> {

                if (item == 0) layout.setBackgroundColor(0xFFFF0000);
                if (item == 1) layout.setBackgroundColor(0xFFFFFF00);
                if (item == 2) layout.setBackgroundColor(0xFF00FF00);
                Toast.makeText(this, items[item], Toast.LENGTH_SHORT).show();
            });
            builder.show();
        });
    }
}
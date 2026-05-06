package com.example.clicker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int count = 0;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        Button btnPlus = findViewById(R.id.btnPlus);
        Button btnMinus = findViewById(R.id.btnMinus);
        Button btnReset = findViewById(R.id.btnReset);

        updateText();


        btnPlus.setOnClickListener(v -> {
            count++;
            updateText();
        });


        btnMinus.setOnClickListener(v -> {
            if (count > 0) {
                count--;
                updateText();
            }
        });


        btnReset.setOnClickListener(v -> {
            count = 0;
            updateText();
        });
    }

    private void updateText() {
        textView.setText("Вы нажали кнопку " + count + " " + getWordForm(count));
    }

    private String getWordForm(int number) {
        if (number % 10 == 1 && number % 100 != 11) {
            return "раз";
        } else if (number % 10 >= 2 && number % 10 <= 4 &&
                (number % 100 < 10 || number % 100 >= 20)) {
            return "раза";
        } else {
            return "раз";
        }
    }
}

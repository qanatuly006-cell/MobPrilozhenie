package com.example.labki;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    int randomNumber;
    TextView textView;
    EditText editText;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        editText = findViewById(R.id.editTextNumber);
        button = findViewById(R.id.buttonCheck);

        Random random = new Random();
        randomNumber = random.nextInt(100) + 1;

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String userInput = editText.getText().toString();

                if (!userInput.isEmpty()) {
                    int userNumber = Integer.parseInt(userInput);

                    if (userNumber > randomNumber) {
                        textView.setText("Меньше!");
                    } else if (userNumber < randomNumber) {
                        textView.setText("Больше!");
                    } else {
                        textView.setText("Угадал!");
                    }
                }
            }
        });
    }
}
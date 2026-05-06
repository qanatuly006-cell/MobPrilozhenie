package com.example.sro25;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int targetNumber;
    private int maxRange = 10;
    private Random random = new Random();

    private TextView tvInstruction;
    private EditText etGuess;
    private Button btnGuess;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Угадай число");
        }

        tvInstruction = findViewById(R.id.tv_instruction);
        etGuess = findViewById(R.id.et_guess);
        btnGuess = findViewById(R.id.btn_guess);
        tvResult = findViewById(R.id.tv_result);

        startNewGame();

        btnGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });
    }

    private void startNewGame() {
        targetNumber = random.nextInt(maxRange) + 1;
        tvInstruction.setText("Угадайте число от 1 до " + maxRange);
        tvResult.setText("");
        etGuess.setText("");
        Toast.makeText(this, "Новая игра началась!", Toast.LENGTH_SHORT).show();
    }

    private void checkGuess() {
        String input = etGuess.getText().toString();
        if (input.isEmpty()) {
            tvResult.setText("Введите число!");
            return;
        }

        try {
            int guess = Integer.parseInt(input);
            if (guess < 1 || guess > maxRange) {
                tvResult.setText("Число должно быть от 1 до " + maxRange);
            } else if (guess < targetNumber) {
                tvResult.setText("Загаданное число больше");
            } else if (guess > targetNumber) {
                tvResult.setText("Загаданное число меньше");
            } else {
                tvResult.setText("Поздравляем! Вы угадали число " + targetNumber + "!");
                btnGuess.setEnabled(false);
            }
        } catch (NumberFormatException e) {
            tvResult.setText("Некорректный ввод");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_new_game) {
            btnGuess.setEnabled(true);
            startNewGame();
            return true;
        } else if (id == R.id.menu_difficulty_easy) {
            maxRange = 10;
            btnGuess.setEnabled(true);
            startNewGame();
            return true;
        } else if (id == R.id.menu_difficulty_medium) {
            maxRange = 50;
            btnGuess.setEnabled(true);
            startNewGame();
            return true;
        } else if (id == R.id.menu_difficulty_hard) {
            maxRange = 100;
            btnGuess.setEnabled(true);
            startNewGame();
            return true;
        } else if (id == R.id.menu_exit) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
package com.example.asup;

import android.content.*;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class LoginActivity extends AppCompatActivity {
    EditText emailEt, passwordEt;
    RadioButton adminRb;
    FirebaseAuth auth;
    DatabaseReference db;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);
        auth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance().getReference();

        boolean isDark = getSharedPreferences("app", MODE_PRIVATE)
                .getBoolean("dark", false);

        androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
                isDark
                        ? androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_YES
                        : androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
        );

        if (auth.getCurrentUser() != null) {
            String uid = auth.getCurrentUser().getUid();

            db.child("users").child(uid).child("role").get().addOnSuccessListener(s -> {
                String role = String.valueOf(s.getValue());

                if ("admin".equals(role)) {
                    startActivity(new Intent(this, AdminMainActivity.class));
                } else if ("user".equals(role)) {
                    startActivity(new Intent(this, MainActivity.class));
                } else {
                    FirebaseAuth.getInstance().signOut();
                    Toast.makeText(this, "Роль аккаунта не найдена", Toast.LENGTH_SHORT).show();
                    return;
                }

                finish();
            });
        }

        emailEt = findViewById(R.id.emailEt);
        passwordEt = findViewById(R.id.passwordEt);
        adminRb = findViewById(R.id.adminRb);

        findViewById(R.id.loginBtn).setOnClickListener(v -> login());
        findViewById(R.id.registerTv).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    void login() {
        String email = emailEt.getText().toString().trim();
        String pass = passwordEt.getText().toString().trim();
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Заполните поля", Toast.LENGTH_SHORT).show();
            return;
        }
        auth.signInWithEmailAndPassword(email, pass).addOnSuccessListener(r -> {
            String uid = auth.getCurrentUser().getUid();
            db.child("users").child(uid).child("role").get().addOnSuccessListener(s -> {
                String role = String.valueOf(s.getValue());
                boolean wantAdmin = adminRb.isChecked();

                if (wantAdmin) {
                    if ("admin".equals(role)) {
                        startActivity(new Intent(this, AdminMainActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, "У аккаунта нет прав администратора", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    if ("user".equals(role)) {
                        startActivity(new Intent(this, MainActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, "Администратор должен входить через режим администратора", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }).addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

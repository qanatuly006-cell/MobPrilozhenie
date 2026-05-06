package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {
    EditText nameEt, emailEt, passwordEt;
    FirebaseAuth auth;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_register);
        auth = FirebaseAuth.getInstance();
        nameEt = findViewById(R.id.nameEt);
        emailEt = findViewById(R.id.emailEt);
        passwordEt = findViewById(R.id.passwordEt);
        findViewById(R.id.registerBtn).setOnClickListener(v -> register());
    }

    void register() {
        String name = nameEt.getText().toString().trim();
        String email = emailEt.getText().toString().trim();
        String pass = passwordEt.getText().toString().trim();
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Заполните поля", Toast.LENGTH_SHORT).show();
            return;
        }
        auth.createUserWithEmailAndPassword(email, pass).addOnSuccessListener(r -> {
            String uid = auth.getCurrentUser().getUid();
            UserModel user = new UserModel(uid, name, email, "user");
            FirebaseDatabase.getInstance().getReference("users").child(uid).setValue(user);
            Toast.makeText(this, "Аккаунт создан", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

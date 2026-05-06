package com.example.asup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class ProfileActivity extends AppCompatActivity {

    TextView nameTv, emailTv, reviewsTv, favoritesTv;
    DatabaseReference db;
    String uid;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_profile);

        nameTv = findViewById(R.id.nameTv);
        emailTv = findViewById(R.id.emailTv);
        reviewsTv = findViewById(R.id.reviewsTv);
        favoritesTv = findViewById(R.id.favoritesTv);

        uid = FirebaseAuth.getInstance().getUid();
        db = FirebaseDatabase.getInstance().getReference();

        loadUserInfo();
        loadUserReviews();
        loadFavorites();

        findViewById(R.id.logoutBtn).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    void loadUserInfo() {
        if (uid == null) return;

        db.child("users").child(uid).get().addOnSuccessListener(snapshot -> {
            UserModel user = snapshot.getValue(UserModel.class);

            if (user != null) {
                nameTv.setText(user.name);
                emailTv.setText(user.email);
            }
        });
    }

    void loadUserReviews() {
        if (uid == null) return;

        db.child("reviews").orderByChild("userId").equalTo(uid)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        StringBuilder builder = new StringBuilder();

                        for (DataSnapshot d : snapshot.getChildren()) {
                            Review review = d.getValue(Review.class);

                            if (review != null) {
                                builder.append("★ ")
                                        .append(review.rating)
                                        .append("\n")
                                        .append(review.text == null || review.text.isEmpty()
                                                ? "Без комментария"
                                                : review.text)
                                        .append("\n\n");
                            }
                        }

                        reviewsTv.setText(builder.length() == 0
                                ? "Пока оценок нет"
                                : builder.toString());
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {}
                });
    }

    void loadFavorites() {
        if (uid == null) return;

        db.child("favorites").child(uid)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        StringBuilder builder = new StringBuilder();

                        for (DataSnapshot fav : snapshot.getChildren()) {
                            String restaurantId = fav.getKey();

                            db.child("restaurants").child(restaurantId).get()
                                    .addOnSuccessListener(data -> {
                                        Restaurant r = data.getValue(Restaurant.class);

                                        if (r != null) {
                                            favoritesTv.append("• " + r.name + "\n" + r.address + "\n\n");
                                        }
                                    });
                        }

                        favoritesTv.setText("");

                        if (!snapshot.exists()) {
                            favoritesTv.setText("Пока избранных ресторанов нет");
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {}
                });
    }
}
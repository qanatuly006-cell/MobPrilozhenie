package com.example.asup;

import android.content.*;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.*;

public class AdminMainActivity extends AppCompatActivity {
    TextView restCountTv, userCountTv, reviewCountTv, avgRatingTv;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_admin_main);
        restCountTv = findViewById(R.id.restCountTv);
        userCountTv = findViewById(R.id.userCountTv);
        reviewCountTv = findViewById(R.id.reviewCountTv);
        avgRatingTv = findViewById(R.id.avgRatingTv);

        findViewById(R.id.addBtn).setOnClickListener(v -> startActivity(new Intent(this, AddEditRestaurantActivity.class)));

        findViewById(R.id.logoutBtn).setOnClickListener(v -> {
            com.google.firebase.auth.FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        com.google.android.material.bottomnavigation.BottomNavigationView nav = findViewById(R.id.adminBottomNav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_admin_home) {
                return true;
            } else if (id == R.id.nav_admin_rest) {
                startActivity(new Intent(this, AdminRestaurantActivity.class));
                return true;
            } else if (id == R.id.nav_admin_users) {
                startActivity(new Intent(this, AdminUsersActivity.class));
                return true;
            } else if (id == R.id.nav_admin_reviews) {
                startActivity(new Intent(this, AdminReviewsActivity.class));
                return true;
            }

            return false;
        });
        loadStats();
    }


    void loadStats() {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference();
        db.child("restaurants").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) {
                double sum = 0; int count = 0;
                for (DataSnapshot d : s.getChildren()) {
                    Restaurant r = d.getValue(Restaurant.class);
                    if (r != null) { sum += r.rating; count++; }
                }
                restCountTv.setText("Всего ресторанов\n" + count);
                avgRatingTv.setText("Средний рейтинг\n" + (count == 0 ? 0 : String.format("%.1f", sum / count)));
            }
            public void onCancelled(DatabaseError e) {}
        });
        db.child("users").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) { userCountTv.setText("Активных пользователей\n" + s.getChildrenCount()); }
            public void onCancelled(DatabaseError e) {}
        });
        db.child("reviews").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) { reviewCountTv.setText("Отзывов\n" + s.getChildrenCount()); }
            public void onCancelled(DatabaseError e) {}
        });
    }
}

package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class RestaurantDetailActivity extends AppCompatActivity {
    String id;
    Restaurant restaurant;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_restaurant_detail);
        id = getIntent().getStringExtra("id");
        findViewById(R.id.backBtn).setOnClickListener(v -> finish());
        findViewById(R.id.sendReviewBtn).setOnClickListener(v -> sendReview());
        findViewById(R.id.favBtn).setOnClickListener(v -> addFav());
        findViewById(R.id.callBtn).setOnClickListener(v -> {
            if (restaurant == null || restaurant.phone == null) return;
            android.content.Intent intent = new android.content.Intent(
                    android.content.Intent.ACTION_DIAL,
                    android.net.Uri.parse("tel:" + restaurant.phone)
            );
            startActivity(intent);
        });

        load();
        loadReviews();
    }

    void loadReviews() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("reviews");

        ref.orderByChild("restaurantId").equalTo(id)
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

                        TextView reviewsListTv = findViewById(R.id.reviewsListTv);

                        if (builder.length() == 0) {
                            reviewsListTv.setText("Пока отзывов нет");
                        } else {
                            reviewsListTv.setText(builder.toString());
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {}
                });
    }
    void load() {
        FirebaseDatabase.getInstance().getReference("restaurants").child(id).get().addOnSuccessListener(s -> {
            restaurant = s.getValue(Restaurant.class);
            if (restaurant == null) return;
            ((TextView)findViewById(R.id.nameTv)).setText(restaurant.name);
            ((TextView)findViewById(R.id.cuisineTv)).setText(restaurant.cuisine);
            ((TextView)findViewById(R.id.ratingTv)).setText("★ " + restaurant.rating + " (" + restaurant.reviewsCount + " отзывов)    " + restaurant.priceRange);
            ((TextView)findViewById(R.id.descriptionTv)).setText(restaurant.description);
            ((TextView)findViewById(R.id.addressTv)).setText("Адрес\n" + restaurant.address);
            ((TextView)findViewById(R.id.phoneTv)).setText("Телефон\n" + restaurant.phone);
            ((TextView)findViewById(R.id.hoursTv)).setText("Часы работы\n" + restaurant.hours);
            ((TextView)findViewById(R.id.menuTv)).setText(restaurant.menu);
            ((TextView)findViewById(R.id.tagsTv)).setText(restaurant.tags);
            Glide.with(this).load(restaurant.photoUrl).placeholder(android.R.drawable.ic_menu_gallery).into((ImageView)findViewById(R.id.photoIv));
        });
    }

    void addFav() {
        String uid = FirebaseAuth.getInstance().getUid();
        if (uid != null) FirebaseDatabase.getInstance().getReference("favorites").child(uid).child(id).setValue(true);
        Toast.makeText(this, "Добавлено в избранное", Toast.LENGTH_SHORT).show();
    }

    void sendReview() {
        String uid = FirebaseAuth.getInstance().getUid();
        if (uid == null) return;

        float rating = ((RatingBar) findViewById(R.id.ratingBar)).getRating();
        String text = ((EditText) findViewById(R.id.reviewEt)).getText().toString();

        if (rating == 0) {
            Toast.makeText(this, "Поставьте оценку", Toast.LENGTH_SHORT).show();
            return;
        }

        String rid = FirebaseDatabase.getInstance().getReference("reviews").push().getKey();

        Review review = new Review(
                rid,
                id,
                uid,
                text,
                rating,
                System.currentTimeMillis()
        );

        DatabaseReference db = FirebaseDatabase.getInstance().getReference();

        db.child("reviews").child(rid).setValue(review)
                .addOnSuccessListener(v -> updateRestaurantRating(rating));
    }
    void updateRestaurantRating(float newRating) {
        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReference("restaurants")
                .child(id);

        ref.get().addOnSuccessListener(snapshot -> {
            Restaurant r = snapshot.getValue(Restaurant.class);
            if (r == null) return;

            double total = r.rating * r.reviewsCount;
            total += newRating;

            int newCount = r.reviewsCount + 1;
            double newAvg = total / newCount;

            ref.child("rating").setValue(newAvg);
            ref.child("reviewsCount").setValue(newCount);

            Toast.makeText(this, "Отзыв добавлен", Toast.LENGTH_SHORT).show();
        });
    }
}

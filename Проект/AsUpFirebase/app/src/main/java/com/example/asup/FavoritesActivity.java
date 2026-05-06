package com.example.asup;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity {

    ArrayList<Restaurant> list = new ArrayList<>();
    RestaurantAdapter adapter;
    DatabaseReference db;
    String uid;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_simple_list);

        ((TextView) findViewById(R.id.titleTv)).setText("Избранное");

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RestaurantAdapter(this, list, false);
        rv.setAdapter(adapter);

        uid = FirebaseAuth.getInstance().getUid();
        db = FirebaseDatabase.getInstance().getReference();

        loadFavorites();
    }

    void loadFavorites() {
        if (uid == null) return;

        db.child("favorites").child(uid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                list.clear();

                for (DataSnapshot fav : snapshot.getChildren()) {
                    String restaurantId = fav.getKey();

                    db.child("restaurants").child(restaurantId).get()
                            .addOnSuccessListener(data -> {
                                Restaurant r = data.getValue(Restaurant.class);
                                if (r != null) {
                                    list.add(r);
                                    adapter.notifyDataSetChanged();
                                }
                            });
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {}
        });
    }
}
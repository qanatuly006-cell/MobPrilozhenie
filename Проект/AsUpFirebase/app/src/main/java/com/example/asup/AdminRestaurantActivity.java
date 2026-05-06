package com.example.asup;

import android.os.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import android.widget.*;
import com.google.firebase.database.*;
import java.util.*;

public class AdminRestaurantActivity extends AppCompatActivity {
    ArrayList<Restaurant> list = new ArrayList<>();
    RestaurantAdapter adapter;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_simple_list);
        ((TextView)findViewById(R.id.titleTv)).setText("Рестораны и кафе");
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RestaurantAdapter(this, list, true);
        rv.setAdapter(adapter);
        FirebaseDatabase.getInstance().getReference("restaurants").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) {
                list.clear();
                for (DataSnapshot d : s.getChildren()) {
                    Restaurant r = d.getValue(Restaurant.class);
                    if (r != null) list.add(r);
                }
                adapter.notifyDataSetChanged();
            }
            public void onCancelled(DatabaseError e) {}
        });
    }
}

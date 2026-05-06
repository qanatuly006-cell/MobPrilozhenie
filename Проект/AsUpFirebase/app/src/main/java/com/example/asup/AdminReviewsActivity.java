package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.google.firebase.database.*;
import java.util.*;

public class AdminReviewsActivity extends AppCompatActivity {
    ArrayList<String> list = new ArrayList<>();
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_simple_list);
        ((TextView)findViewById(R.id.titleTv)).setText("Отзывы");
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        SimpleTextAdapter adapter = new SimpleTextAdapter(this, list);
        rv.setAdapter(adapter);
        FirebaseDatabase.getInstance().getReference("reviews").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) {
                list.clear();
                for (DataSnapshot d : s.getChildren()) {
                    Review r = d.getValue(Review.class);
                    if (r != null) list.add("★ " + r.rating + "\n" + r.text + "\nРесторан ID: " + r.restaurantId);
                }
                adapter.notifyDataSetChanged();
            }
            public void onCancelled(DatabaseError e) {}
        });
    }
}

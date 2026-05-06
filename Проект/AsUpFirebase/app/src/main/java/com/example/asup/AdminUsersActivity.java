package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.google.firebase.database.*;
import java.util.*;

public class AdminUsersActivity extends AppCompatActivity {
    ArrayList<String> list = new ArrayList<>();
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_simple_list);
        ((TextView)findViewById(R.id.titleTv)).setText("Пользователи");
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        SimpleTextAdapter adapter = new SimpleTextAdapter(this, list);
        rv.setAdapter(adapter);
        FirebaseDatabase.getInstance().getReference("users").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) {
                list.clear();
                for (DataSnapshot d : s.getChildren()) {
                    UserModel u = d.getValue(UserModel.class);
                    if (u != null) list.add(u.name + "\n" + u.email + "\nРоль: " + u.role);
                }
                adapter.notifyDataSetChanged();
            }
            public void onCancelled(DatabaseError e) {}
        });
    }
}

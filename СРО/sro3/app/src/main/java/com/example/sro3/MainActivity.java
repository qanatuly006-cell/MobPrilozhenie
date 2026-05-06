package com.example.sro3;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    TaskAdapter adapter;
    List<Task> taskList = new ArrayList<>();
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        findViewById(R.id.btnAddActivity).setOnClickListener(v -> {
            startActivity(new Intent(this, AddActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }


    private void loadData() {
        taskList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query("tasks", null, null, null, null, null, null);

        if (c.moveToFirst()) {
            int nameIdx = c.getColumnIndex("name");
            int dateIdx = c.getColumnIndex("deadline");
            int catIdx = c.getColumnIndex("category");

            do {
                taskList.add(new Task(c.getString(nameIdx), c.getString(dateIdx), c.getString(catIdx)));
            } while (c.moveToNext());
        }
        c.close();
        adapter = new TaskAdapter(taskList);
        recyclerView.setAdapter(adapter);
    }
}
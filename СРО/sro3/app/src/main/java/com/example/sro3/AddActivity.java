package com.example.sro3;

import android.app.DatePickerDialog;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AddActivity extends AppCompatActivity {
    EditText etName, etDeadline, etCategory;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        etName = findViewById(R.id.etName);
        etDeadline = findViewById(R.id.etDeadline);
        etCategory = findViewById(R.id.etCategory);
        dbHelper = new DBHelper(this);


        etDeadline.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    etDeadline.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            saveTask();
            finish();
        });
    }


    private void saveTask() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", etName.getText().toString());
        cv.put("deadline", etDeadline.getText().toString());
        cv.put("category", etCategory.getText().toString());
        db.insert("tasks", null, cv);
        db.close();
    }
}
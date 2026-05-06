package com.example.asup;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.*;

public class AddEditRestaurantActivity extends AppCompatActivity {
    EditText nameEt, descEt, photoEt, addressEt, phoneEt, cuisineEt, menuEt, hoursEt, priceEt, cityEt;
    String id;
    DatabaseReference ref;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_edit_restaurant);
        ref = FirebaseDatabase.getInstance().getReference("restaurants");
        id = getIntent().getStringExtra("id");

        nameEt = findViewById(R.id.nameEt); descEt = findViewById(R.id.descEt); photoEt = findViewById(R.id.photoEt);
        addressEt = findViewById(R.id.addressEt); phoneEt = findViewById(R.id.phoneEt); cuisineEt = findViewById(R.id.cuisineEt);
        menuEt = findViewById(R.id.menuEt); hoursEt = findViewById(R.id.hoursEt); priceEt = findViewById(R.id.priceEt); cityEt = findViewById(R.id.cityEt);

        if (id != null) load();
        Button deleteBtn = findViewById(R.id.deleteBtn);

        if (id == null) {
            deleteBtn.setVisibility(android.view.View.GONE);
        } else {
            deleteBtn.setVisibility(android.view.View.VISIBLE);
        }

        deleteBtn.setOnClickListener(v -> deleteRestaurant());
        findViewById(R.id.saveBtn).setOnClickListener(v -> save());
    }

    void deleteRestaurant() {
        if (id == null) return;

        new android.app.AlertDialog.Builder(this)
                .setTitle("Удалить ресторан?")
                .setMessage("Это действие нельзя отменить.")
                .setPositiveButton("Удалить", (dialog, which) -> {
                    ref.child(id).removeValue().addOnSuccessListener(v -> {
                        Toast.makeText(this, "Ресторан удалён", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
    void load() {
        ref.child(id).get().addOnSuccessListener(s -> {
            Restaurant r = s.getValue(Restaurant.class);
            if (r == null) return;
            nameEt.setText(r.name); descEt.setText(r.description); photoEt.setText(r.photoUrl);
            addressEt.setText(r.address); phoneEt.setText(r.phone); cuisineEt.setText(r.cuisine);
            menuEt.setText(r.menu); hoursEt.setText(r.hours); priceEt.setText(r.priceRange); cityEt.setText(r.city);
        });
    }

    void save() {
        if (id == null) id = ref.push().getKey();
        if (nameEt.getText().toString().trim().isEmpty()
                || descEt.getText().toString().trim().isEmpty()
                || photoEt.getText().toString().trim().isEmpty()
                || addressEt.getText().toString().trim().isEmpty()
                || phoneEt.getText().toString().trim().isEmpty()
                || cuisineEt.getText().toString().trim().isEmpty()
                || menuEt.getText().toString().trim().isEmpty()
                || hoursEt.getText().toString().trim().isEmpty()
                || priceEt.getText().toString().trim().isEmpty()
                || cityEt.getText().toString().trim().isEmpty()) {

            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }
        Restaurant r = new Restaurant(
                id,
                nameEt.getText().toString(),
                descEt.getText().toString(),
                photoEt.getText().toString(),
                addressEt.getText().toString(),
                phoneEt.getText().toString(),
                cuisineEt.getText().toString(),
                menuEt.getText().toString(),
                hoursEt.getText().toString(),
                priceEt.getText().toString(),
                cuisineEt.getText().toString(),
                cityEt.getText().toString(),
                "active",
                0,
                0
        );
        ref.child(id).setValue(r).addOnSuccessListener(v -> {
            Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}

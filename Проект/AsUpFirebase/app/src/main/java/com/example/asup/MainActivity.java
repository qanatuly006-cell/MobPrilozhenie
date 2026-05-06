package com.example.asup;

import android.content.*;
import android.os.*;
import android.text.*;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.*;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    ArrayList<Restaurant> all = new ArrayList<>();
    ArrayList<Restaurant> shown = new ArrayList<>();
    RestaurantAdapter adapter;
    EditText searchEt;
    DrawerLayout drawerLayout;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        drawerLayout = findViewById(R.id.drawerLayout);
        searchEt = findViewById(R.id.searchEt);

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RestaurantAdapter(this, shown, false);
        rv.setAdapter(adapter);

        findViewById(R.id.menuBtn).setOnClickListener(v -> drawerLayout.open());
        findViewById(R.id.filterBtn).setOnClickListener(v -> showFilter());

        findViewById(R.id.navigationView).setOnClickListener(v -> {});

        searchEt.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) { filter(s.toString()); }
            public void afterTextChanged(Editable e) {}
        });

        setupBottomNav();
        loadRestaurants();
        setupDrawer();
    }

    void setupDrawer() {
        com.google.android.material.navigation.NavigationView nav = findViewById(R.id.navigationView);
        nav.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.drawer_profile) startActivity(new Intent(this, ProfileActivity.class));
            else if (id == R.id.drawer_settings) startActivity(new Intent(this, SettingsActivity.class));
            else if (id == R.id.drawer_support) startActivity(new Intent(this, SupportActivity.class));
            else if (id == R.id.drawer_about) startActivity(new Intent(this, AboutActivity.class));
            else if (id == R.id.drawer_logout) { FirebaseAuth.getInstance().signOut(); startActivity(new Intent(this, LoginActivity.class)); finish(); }
            drawerLayout.close();
            return true;
        });
    }

    void loadRestaurants() {
        FirebaseDatabase.getInstance().getReference("restaurants").addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot s) {
                all.clear();
                for (DataSnapshot d : s.getChildren()) {
                    Restaurant r = d.getValue(Restaurant.class);
                    if (r != null) all.add(r);
                }
                filter(searchEt.getText().toString());
            }
            public void onCancelled(DatabaseError e) {}
        });
    }

    void filter(String q) {
        shown.clear();
        q = q.toLowerCase();
        for (Restaurant r : all) {
            if (r.name.toLowerCase().contains(q) || r.cuisine.toLowerCase().contains(q) || r.address.toLowerCase().contains(q)) shown.add(r);
        }
        adapter.notifyDataSetChanged();
    }

    void showFilter() {
        final String[] items = {
                "Все рестораны",
                "Рейтинг 4.5+",
                "Рейтинг 4.0+",
                "Цена: ₸",
                "Цена: ₸₸",
                "Цена: ₸₸₸",
                "Цена: ₸₸₸₸"
        };

        new android.app.AlertDialog.Builder(this)
                .setTitle("Фильтр")
                .setItems(items, (dialog, which) -> {
                    shown.clear();

                    for (Restaurant r : all) {
                        if (which == 0) {
                            shown.add(r);
                        } else if (which == 1 && r.rating >= 4.5) {
                            shown.add(r);
                        } else if (which == 2 && r.rating >= 4.0) {
                            shown.add(r);
                        } else if (which >= 3 && r.priceRange != null) {
                            String selectedPrice = items[which].replace("Цена: ", "");
                            if (r.priceRange.equals(selectedPrice)) {
                                shown.add(r);
                            }
                        }
                    }

                    adapter.notifyDataSetChanged();
                })
                .show();
    }
    void setupBottomNav() {
        com.google.android.material.bottomnavigation.BottomNavigationView nav = findViewById(R.id.bottomNav);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            } else if (id == R.id.nav_fav) {
                startActivity(new Intent(this, FavoritesActivity.class));
                return true;
            }

            return false;
        });
    }
}

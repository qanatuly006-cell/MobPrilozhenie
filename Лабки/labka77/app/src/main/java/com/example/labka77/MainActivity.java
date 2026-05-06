package com.example.labka77;

import android.app.ListActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends ListActivity {
    String[] screens = { "Открыть инфо (Канары)", "Сменить фон (Диалог)", "Слайдинг" };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setListAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, screens));
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (position == 0) {
            startActivity(new Intent(this, Canari.class));
        } else if (position == 1) {
            startActivity(new Intent(this, DialogActivity.class));
        } else if (position == 2) {
            startActivity(new Intent(this, SlidingActivity.class));
        }

        Toast.makeText(this, "Выбрано: " + screens[position], Toast.LENGTH_SHORT).show();
    }
}
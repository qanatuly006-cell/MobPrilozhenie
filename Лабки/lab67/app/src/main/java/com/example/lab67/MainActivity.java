package com.example.lab67;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);

        // Массив с ID твоих картинок (названия файлов в res/drawable)
        int[] myImages = {R.drawable.pic1, R.drawable.pic2, R.drawable.pic3};
        String[] myTitles = {"Фото 1", "Фото 2", "Фото 3"};

        // Создаем адаптер
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return PageFragment.newInstance(myImages[position]);
            }

            @Override
            public int getItemCount() {
                return myImages.length;
            }
        });

        // Магия связи вкладок и контента
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(myTitles[position]);
        }).attach();
    }
}
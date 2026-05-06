package com.example.labka11;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GalleryActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView tvInfo;
    private List<File> imageFiles;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        imageView = findViewById(R.id.imageView);
        tvInfo = findViewById(R.id.tvInfo);
        Button btnPrev = findViewById(R.id.btnPrev);
        Button btnNext = findViewById(R.id.btnNext);

        loadImageFiles();
        showImage();

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageFiles.size() > 0) {
                    currentIndex = (currentIndex - 1 + imageFiles.size()) % imageFiles.size();
                    showImage();
                }
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageFiles.size() > 0) {
                    currentIndex = (currentIndex + 1) % imageFiles.size();
                    showImage();
                }
            }
        });
    }

    private void loadImageFiles() {
        imageFiles = new ArrayList<>();
        File dir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (dir != null && dir.exists()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.getName().endsWith(".jpg") || file.getName().endsWith(".png")) {
                        imageFiles.add(file);
                    }
                }
            }
        }
    }

    private void showImage() {
        if (imageFiles == null || imageFiles.isEmpty()) {
            tvInfo.setText("0/0");
            return;
        }

        File currentFile = imageFiles.get(currentIndex);
        Bitmap bitmap = BitmapFactory.decodeFile(currentFile.getAbsolutePath());
        imageView.setImageBitmap(bitmap);
        tvInfo.setText((currentIndex + 1) + " / " + imageFiles.size());
    }
}
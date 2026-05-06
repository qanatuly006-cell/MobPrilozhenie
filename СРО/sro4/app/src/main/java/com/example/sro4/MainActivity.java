package com.example.sro4;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etName, etBirthDate;
    private Spinner spinnerGroup;
    private SeekBar sbAge;
    private TextView tvAgeValue;
    private Button btnSave, btnLoad, btnPhoto, btnClear;
    private ImageView ivPhoto;

    private static final String PREF_NAME = "StudentPrefs";
    private static final String KEY_NAME = "name";
    private static final String KEY_GROUP = "group";
    private static final String KEY_AGE = "age";
    private static final String KEY_BIRTH_DATE = "birth_date";
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final String PHOTO_FILE_NAME = "student_photo.jpg";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etBirthDate = findViewById(R.id.etBirthDate);
        spinnerGroup = findViewById(R.id.spinnerGroup);
        sbAge = findViewById(R.id.sbAge);
        tvAgeValue = findViewById(R.id.tvAgeValue);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        btnPhoto = findViewById(R.id.btnPhoto);
        btnClear = findViewById(R.id.btnClear);
        ivPhoto = findViewById(R.id.ivPhoto);

        btnSave.setOnClickListener(this);
        btnLoad.setOnClickListener(this);
        btnPhoto.setOnClickListener(this);
        btnClear.setOnClickListener(this);

        etBirthDate.setOnClickListener(v -> showDatePickerDialog());

        sbAge.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvAgeValue.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        loadData();
        loadPhoto();
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveData();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btnSave) {
            saveData();
            Toast.makeText(this, "Данные сохранены", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.btnLoad) {
            loadData();
            loadPhoto();
            Toast.makeText(this, "Данные восстановлены", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.btnPhoto) {
            dispatchTakePictureIntent();
        } else if (id == R.id.btnClear) {
            clearAll();
        }
    }

    private void clearAll() {
        etName.setText("");
        etBirthDate.setText("");
        spinnerGroup.setSelection(0);
        sbAge.setProgress(18);
        tvAgeValue.setText("18");
        ivPhoto.setImageDrawable(null);
        ivPhoto.setBackgroundColor(0xFFEEEEEE);


        File file = new File(getFilesDir(), PHOTO_FILE_NAME);
        if (file.exists()) {
            file.delete();
        }


        SharedPreferences pref = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        pref.edit().clear().apply();

        Toast.makeText(this, "Все данные удалены", Toast.LENGTH_SHORT).show();
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } catch (Exception e) {
            Toast.makeText(this, "Камера недоступна", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            if (imageBitmap != null) {
                ivPhoto.setImageBitmap(imageBitmap);
                savePhoto(imageBitmap);
            }
        }
    }

    private void savePhoto(Bitmap bitmap) {
        File file = new File(getFilesDir(), PHOTO_FILE_NAME);
        try (FileOutputStream fos = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadPhoto() {
        File file = new File(getFilesDir(), PHOTO_FILE_NAME);
        if (file.exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmap != null) {
                ivPhoto.setImageBitmap(bitmap);
            }
        }
    }

    private void showDatePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String date = dayOfMonth + "." + (monthOfYear + 1) + "." + year1;
                    etBirthDate.setText(date);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void saveData() {
        SharedPreferences pref = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor ed = pref.edit();
        ed.putString(KEY_NAME, etName.getText().toString());
        ed.putInt(KEY_GROUP, spinnerGroup.getSelectedItemPosition());
        ed.putInt(KEY_AGE, sbAge.getProgress());
        ed.putString(KEY_BIRTH_DATE, etBirthDate.getText().toString());
        ed.apply();
    } 

    private void loadData() {
        SharedPreferences pref = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        etName.setText(pref.getString(KEY_NAME, ""));
        spinnerGroup.setSelection(pref.getInt(KEY_GROUP, 0));
        int age = pref.getInt(KEY_AGE, 18);
        sbAge.setProgress(age);
        tvAgeValue.setText(String.valueOf(age));
        etBirthDate.setText(pref.getString(KEY_BIRTH_DATE, ""));
    }
}

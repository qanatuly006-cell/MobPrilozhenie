package com.example.labka11;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MediaActivity extends AppCompatActivity {

    private static final int PICK_FILE_REQUEST = 1;
    private MediaPlayer mediaPlayer;
    private VideoView videoView;
    private CheckBox cbLoop;
    private EditText etPath;
    private Uri selectedFileUri;
    private boolean isVideo = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        cbLoop = findViewById(R.id.cbLoop);
        etPath = findViewById(R.id.etPath);
        videoView = new VideoView(this);

        findViewById(R.id.btnSelectFile).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFilePicker();
            }
        });
    }

    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        String[] mimeTypes = {"audio/*", "video/*"};
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        startActivityForResult(intent, PICK_FILE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            selectedFileUri = data.getData();
            if (selectedFileUri != null) {
                etPath.setText(selectedFileUri.toString());
                String type = getContentResolver().getType(selectedFileUri);
                isVideo = type != null && type.startsWith("video/");
            }
        }
    }

    public void onClickStart(View v) {
        if (selectedFileUri == null) {
            Toast.makeText(this, "Please select a file first", Toast.LENGTH_SHORT).show();
            return;
        }

        stopAndRelease();

        if (isVideo) {
            playVideo();
        } else {
            playAudio();
        }
    }

    private void playAudio() {
        try {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(this, selectedFileUri);
            mediaPlayer.setLooping(cbLoop.isChecked());
            mediaPlayer.prepare();
            mediaPlayer.start();
            Toast.makeText(this, "Playing Audio", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error playing audio", Toast.LENGTH_SHORT).show();
        }
    }

    private void playVideo() {

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(selectedFileUri, "video/*");
        startActivity(intent);
    }

    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.b_Pause) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        } else if (id == R.id.b_Resume) {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        } else if (id == R.id.b_Stop) {
            stopAndRelease();
        }
    }

    private void stopAndRelease() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAndRelease();
    }
}

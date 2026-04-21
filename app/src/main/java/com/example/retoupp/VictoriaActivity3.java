package com.example.retoupp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class VictoriaActivity3 extends AppCompatActivity {
    VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_victoria3);

        videoView = findViewById(R.id.laboratorios);


        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.laboratorios);

        videoView.setVideoURI(uri);
        videoView.start();

        videoView.setOnCompletionListener(mp -> finish());
    }
}
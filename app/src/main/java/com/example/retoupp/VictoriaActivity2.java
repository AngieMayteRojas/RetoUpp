package com.example.retoupp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class VictoriaActivity2 extends AppCompatActivity {


            VideoView videoView;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_victoria2);

                videoView = findViewById(R.id.costos);


                Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.costos);

                videoView.setVideoURI(uri);


                MediaController mediaController = new MediaController(this);
                mediaController.setAnchorView(videoView);
                videoView.setMediaController(mediaController);

                videoView.start();


                videoView.setOnCompletionListener(mp -> {
                    finish();
                });
            }
        }
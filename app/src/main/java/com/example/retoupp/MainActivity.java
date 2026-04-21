package com.example.retoupp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button siguiente;
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        siguiente = findViewById(R.id.btnsig);


        handler.postDelayed(new Runnable() {
            boolean visible = true;

            @Override
            public void run() {
                siguiente.setAlpha(visible ? 1f : 0.5f);
                visible = !visible;
                handler.postDelayed(this, 500);
            }
        }, 500);


        siguiente.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,ElegirAvatarActivity.class);
            startActivity(intent);
        });
    }
}
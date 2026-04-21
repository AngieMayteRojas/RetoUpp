package com.example.retoupp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class SocialActivity extends AppCompatActivity {

    ImageView btnFacebook, btnInstagram, btnCorreo;


    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_social);

        btnFacebook = findViewById(R.id.btnFacebook);
        btnInstagram = findViewById(R.id.btnInstagram);
        btnCorreo = findViewById(R.id.btnCorreo);


        btnFacebook.setOnClickListener(v ->
                abrir("https://www.facebook.com/share/1DhnQgE4DN/")
        );

        btnInstagram.setOnClickListener(v ->
                abrir("https://www.instagram.com/universidadpolitecnicadepue?igsh=MTdlZ2Y2b3c4ZTh3aw==")
        );

        btnCorreo.setOnClickListener(v ->
                abrir("serv.escolares@uppuebla.edu.mx")
        );


    }

    private void abrir(String url) {
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(i);
    }
}
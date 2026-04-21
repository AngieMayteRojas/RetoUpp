package com.example.retoupp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DerriotaActivity1 extends AppCompatActivity {

        ImageView avatar, btnReintentar, btnHome;
        TextView txtDerrota;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_derriota1);

            avatar = findViewById(R.id.avatarDerrota);
            btnReintentar = findViewById(R.id.btnReintentarImg);
            btnHome = findViewById(R.id.btnHomeImg);
            txtDerrota = findViewById(R.id.txtDerrota);

            String nombre = getIntent().getStringExtra("avatarNombre");

            if ("juanchita".equals(nombre)) {
                avatar.setImageResource(R.drawable.juanchita);
            } else {
                avatar.setImageResource(R.drawable.juanchito);
            }

            txtDerrota.setText("¡PERDISTE!");

            btnReintentar.setOnClickListener(v -> {
                startActivity(new Intent(this, CostosActivity.class));
                finish();
            });


            btnHome.setOnClickListener(v -> {
                startActivity(new Intent(this, MapaActivity.class));
                finish();
            });


            efectoBoton(btnReintentar);
            efectoBoton(btnHome);
        }

        private void efectoBoton(ImageView btn) {
            btn.setOnTouchListener((v, event) -> {
                v.setScaleX(0.9f);
                v.setScaleY(0.9f);

                v.postDelayed(() -> {
                    v.setScaleX(1f);
                    v.setScaleY(1f);
                }, 100);

                return false;
            });
        }
    }
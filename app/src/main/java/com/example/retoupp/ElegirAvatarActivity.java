package com.example.retoupp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ElegirAvatarActivity extends AppCompatActivity {

    ImageView imgSeleccionado, btnContinuar;
    CardView cardJuanchito, cardPoli;

    String avatarSeleccionado = "";

    MediaPlayer mp; 

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elegir_avatar);

        imgSeleccionado = findViewById(R.id.imgSeleccionado);
        cardJuanchito = findViewById(R.id.cardJuanchito);
        cardPoli = findViewById(R.id.cardPoli);
        btnContinuar = findViewById(R.id.btnContinuar);


        cardJuanchito.setOnClickListener(v -> {
            seleccionar(cardJuanchito, cardPoli);
            imgSeleccionado.setImageResource(R.drawable.juanchito);
            avatarSeleccionado = "juanchito";

            reproducirAudio(R.raw.juanchito); // 🔊
        });


        cardPoli.setOnClickListener(v -> {
            seleccionar(cardPoli, cardJuanchito);
            imgSeleccionado.setImageResource(R.drawable.juanchita);
            avatarSeleccionado = "juanchita";

            reproducirAudio(R.raw.juanchita); // 🔊
        });


        btnContinuar.setOnClickListener(v -> {

            if (avatarSeleccionado.isEmpty()) return;

            Intent intent = new Intent(ElegirAvatarActivity.this, MapaActivity.class);
            intent.putExtra("avatar", avatarSeleccionado);
            startActivity(intent);
        });
    }


    private void reproducirAudio(int audioRes) {

        if (mp != null) {
            mp.release(); // liberar audio anterior
        }

        mp = MediaPlayer.create(this, audioRes);
        mp.start();

        mp.setOnCompletionListener(mediaPlayer -> {
            mediaPlayer.release();
        });
    }


    private void seleccionar(CardView seleccionada, CardView otra) {

        otra.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(150)
                .start();

        otra.setCardElevation(8f);

        seleccionada.animate()
                .scaleX(1.2f)
                .scaleY(1.2f)
                .setDuration(150)
                .start();

        seleccionada.setCardElevation(20f);
    }

    @Override
    protected void onDestroy() {
        if (mp != null) {
            mp.release();
        }
        super.onDestroy();
    }
}
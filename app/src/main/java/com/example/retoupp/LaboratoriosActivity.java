package com.example.retoupp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LaboratoriosActivity extends AppCompatActivity {

    TextView txtPuntos, txtVidas;

    int puntos = 0;
    int vidas = 3;

    boolean[] encontrados = new boolean[6];

    MediaPlayer sonidoCorrecto, sonidoError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab);

        txtPuntos = findViewById(R.id.txtPuntos);
        txtVidas = findViewById(R.id.txtVidas);

        sonidoCorrecto = MediaPlayer.create(this, R.raw.correcto);
        sonidoError = MediaPlayer.create(this, R.raw.incorrecto);

        View zona1 = findViewById(R.id.zona1);
        View zona2 = findViewById(R.id.zona2);
        View zona3 = findViewById(R.id.zona3);
        View zona4 = findViewById(R.id.zona4);
        View zona5 = findViewById(R.id.zona5);
        View zona6 = findViewById(R.id.zona6);

        configurarZona(zona1, 0, "Mecatronica");
        configurarZona(zona2, 1, "Tecnologias");
        configurarZona(zona3, 2, "Financiera");
        configurarZona(zona4, 3, "Biotecnologia");
        configurarZona(zona5, 4, "Industrial");
        configurarZona(zona6, 5, "Automotriz");

        // Click fuera de zonas = error
        findViewById(R.id.imgEscena).setOnClickListener(v -> {
            perderVida();
        });
    }

    private void configurarZona(View zona, int index, String nombre) {

        zona.setOnClickListener(v -> {

            if (!encontrados[index]) {

                encontrados[index] = true;
                puntos += 10;

                txtPuntos.setText("Puntos: " + puntos);
                sonidoCorrecto.start();

                Toast.makeText(this, "Encontraste: " + nombre, Toast.LENGTH_SHORT).show();

                // marcar zona
                zona.setBackgroundColor(0x5500FF00);

                verificarVictoria();

            } else {
                Toast.makeText(this, "Ya encontrado", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void perderVida() {
        vidas--;

        txtVidas.setText("Vidas: " + "❤️".repeat(Math.max(0, vidas)));

        sonidoError.start();

        if (vidas <= 0) {
            Intent intent = new Intent(this, DerriotaActivity2.class);
            startActivity(intent);
            finish();
        }
    }

    private void verificarVictoria() {
        for (boolean e : encontrados) {
            if (!e) return;
        }

        Intent intent = new Intent(this, VictoriaActivity3.class);
        startActivity(intent);
        finish();
    }
}
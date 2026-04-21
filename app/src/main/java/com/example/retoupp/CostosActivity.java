package com.example.retoupp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class CostosActivity extends AppCompatActivity {

    TextView txtInfo, txtPregunta, txtPuntos, txtVidas;
    LinearLayout layoutOpciones;
    Button btn1, btn2, btn3;
    ImageView btnHomeImg;

    int puntos = 0;
    int vidas = 3;

    int indiceTarjeta = 0;
    int indicePregunta = 0;

    Random random = new Random();


    MediaPlayer sonidoCorrecto, sonidoIncorrecto;

    String[] tarjetas = {
            "Examen de admisión\n $450",
            "Cuota cuatrimestral\n $2015",
            "Cuota inscripción\n $590",
            "Credencial estudiantil\n $100"
    };

    String[][] preguntas = {
            {"¿Costo del examen?", "$300", "$450", "$600", "$450"},
            {"¿Cuota cuatrimestral?", "$1500", "$2015", "$3000", "$2015"},
            {"¿Costo inscripción?", "$400", "$590", "$800", "$590"},
            {"¿Costo credencial?", "$50", "$100", "$200", "$100"}
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_costos2);

        txtInfo = findViewById(R.id.txtInfo);
        txtPregunta = findViewById(R.id.txtPregunta);
        txtPuntos = findViewById(R.id.txtPuntos);
        txtVidas = findViewById(R.id.txtVidas);
        btnHomeImg = findViewById(R.id.btnHomeImg);

        layoutOpciones = findViewById(R.id.layoutOpciones);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);

        sonidoCorrecto = MediaPlayer.create(this, R.raw.correcto);
        sonidoIncorrecto = MediaPlayer.create(this, R.raw.incorrecto);

        actualizarUI();
        mostrarTarjetas();

        btnHomeImg.setOnClickListener(v -> {
            startActivity(new Intent(this, MapaActivity.class));
            finish();
        });

    }


    private void mostrarTarjetas() {

        if (indiceTarjeta < tarjetas.length) {

            txtInfo.setText(tarjetas[indiceTarjeta]);
            txtInfo.setVisibility(View.VISIBLE);

            txtPregunta.setVisibility(View.GONE);
            layoutOpciones.setVisibility(View.GONE);

            indiceTarjeta++;

            new Handler().postDelayed(this::mostrarTarjetas, 1500);

        } else {
            iniciarPreguntas();
        }
    }


    private void iniciarPreguntas() {
        mostrarPregunta();
    }

    private void mostrarPregunta() {

        indicePregunta = random.nextInt(preguntas.length);
        String[] actual = preguntas[indicePregunta];

        txtInfo.setVisibility(View.GONE);

        txtPregunta.setText(actual[0]);
        txtPregunta.setVisibility(View.VISIBLE);

        btn1.setText(actual[1]);
        btn2.setText(actual[2]);
        btn3.setText(actual[3]);

        layoutOpciones.setVisibility(View.VISIBLE);

        btn1.setOnClickListener(v -> verificar(btn1.getText().toString(), actual[4]));
        btn2.setOnClickListener(v -> verificar(btn2.getText().toString(), actual[4]));
        btn3.setOnClickListener(v -> verificar(btn3.getText().toString(), actual[4]));
    }

    private void verificar(String respuesta, String correcta) {

        if (respuesta.equals(correcta)) {
            puntos += 70;


            if (sonidoCorrecto != null) {
                sonidoCorrecto.start();
            }

        } else {
            vidas--;


            if (sonidoIncorrecto != null) {
                sonidoIncorrecto.start();
            }
        }

        actualizarUI();

        if (vidas <= 0) {
            irADerrota();
            return;
        }

        if (puntos >= 250) {
            irAVictoria();
            return;
        }

        new Handler().postDelayed(this::mostrarPregunta, 700);
    }

    private void actualizarUI() {
        txtPuntos.setText("Puntos: " + puntos);

        StringBuilder corazones = new StringBuilder();
        for (int i = 0; i < vidas; i++) {
            corazones.append("❤️");
        }
        txtVidas.setText(corazones.toString());
    }

    private void irAVictoria() {
        Intent intent = new Intent(this, VictoriaActivity2.class);
        startActivity(intent);
        finish();
    }

    private void irADerrota() {
        Intent intent = new Intent(this, DerriotaActivity1.class);
        intent.putExtra("puntos", puntos);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (sonidoCorrecto != null) {
            sonidoCorrecto.release();
            sonidoCorrecto = null;
        }

        if (sonidoIncorrecto != null) {
            sonidoIncorrecto.release();
            sonidoIncorrecto = null;
        }
    }
}
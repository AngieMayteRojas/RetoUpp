package com.example.retoupp;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class BeneficiosActivity extends AppCompatActivity {

    String[] palabras = {"INTERCAMBIOS", "BECAS", "IMSS", "INCUBADORA", "CIEES"};

    int[] colores = {
            Color.GREEN,
            Color.CYAN,
            Color.YELLOW,
            Color.MAGENTA,
            Color.RED
    };

    int filas = 12, columnas = 12;
    char[][] tablero = new char[filas][columnas];
    TextView[][] vistas = new TextView[filas][columnas];

    ArrayList<String> encontradas = new ArrayList<>();
    ArrayList<TextView> seleccion = new ArrayList<>();

    GridLayout grid;

    int startRow = -1, startCol = -1;

    MediaPlayer mp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beneficios);

        grid = findViewById(R.id.grid);

        generarTablero();

        grid.post(this::mostrarTablero);

        grid.setOnTouchListener((v, event) -> manejarToque(event));
    }

    void reproducirAudio(String palabra) {

        if (mp != null) {
            mp.release();
        }

        int audio = 0;

        switch (palabra) {
            case "INTERCAMBIOS":
                audio = R.raw.interca;
                break;
            case "BECAS":
                audio = R.raw.becas;
                break;
            case "IMSS":
                audio = R.raw.imss;
                break;
            case "INCUBADORA":
                audio = R.raw.incubadora;
                break;
            case "CIEES":
                audio = R.raw.ciees;
                break;
        }

        if (audio != 0) {
            mp = MediaPlayer.create(this, audio);
            mp.start();

            mp.setOnCompletionListener(MediaPlayer::release);
        }
    }

    void generarTablero() {

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = '-';
            }
        }

        for (String palabra : palabras) {

            boolean colocada = false;

            while (!colocada) {

                int fila = (int) (Math.random() * filas);
                int col = (int) (Math.random() * columnas);

                boolean horizontal = Math.random() < 0.5;

                int df = horizontal ? 0 : 1;
                int dc = horizontal ? 1 : 0;

                if (puedeColocar(palabra, fila, col, df, dc)) {
                    colocarPalabra(palabra, fila, col, df, dc);
                    colocada = true;
                }
            }
        }

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (tablero[i][j] == '-') {
                    tablero[i][j] = (char) ('A' + Math.random() * 26);
                }
            }
        }
    }

    boolean puedeColocar(String palabra, int fila, int col, int df, int dc) {

        for (int i = 0; i < palabra.length(); i++) {

            int f = fila + i * df;
            int c = col + i * dc;

            if (f >= filas || c >= columnas) return false;
            if (tablero[f][c] != '-') return false;
        }

        return true;
    }

    void colocarPalabra(String palabra, int fila, int col, int df, int dc) {
        for (int i = 0; i < palabra.length(); i++) {
            tablero[fila + i * df][col + i * dc] = palabra.charAt(i);
        }
    }

    void mostrarTablero() {

        grid.removeAllViews();

        int anchoPantalla = getResources().getDisplayMetrics().widthPixels;
        int margen = 40;
        int tamañoDisponible = anchoPantalla - margen;
        int tamañoCelda = tamañoDisponible / columnas;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {

                TextView t = new TextView(this);
                t.setText(String.valueOf(tablero[i][j]));
                t.setTextColor(Color.WHITE);
                t.setTextSize(14);
                t.setGravity(android.view.Gravity.CENTER);
                t.setBackgroundColor(Color.parseColor("#1A1A1A"));

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = tamañoCelda;
                params.height = tamañoCelda;
                params.setMargins(2, 2, 2, 2);

                t.setLayoutParams(params);

                vistas[i][j] = t;
                grid.addView(t);
            }
        }
    }

    boolean manejarToque(MotionEvent event) {

        int tamañoCelda = grid.getWidth() / columnas;

        int col = (int) (event.getX() / tamañoCelda);
        int fila = (int) (event.getY() / tamañoCelda);

        if (fila < 0 || fila >= filas || col < 0 || col >= columnas) return true;

        switch (event.getAction()) {

            case MotionEvent.ACTION_DOWN:
                limpiarSeleccion();
                startRow = fila;
                startCol = col;
                seleccionar(fila, col);
                break;

            case MotionEvent.ACTION_MOVE:
                if (fila == startRow || col == startCol) {
                    seleccionar(fila, col);
                }
                break;

            case MotionEvent.ACTION_UP:
                verificar();
                break;
        }

        return true;
    }

    void seleccionar(int fila, int col) {

        TextView t = vistas[fila][col];

        if (!seleccion.contains(t)) {
            t.setBackgroundColor(Color.LTGRAY);
            seleccion.add(t);
        }
    }

    void verificar() {

        StringBuilder palabra = new StringBuilder();

        for (TextView t : seleccion) {
            palabra.append(t.getText().toString());
        }

        String normal = palabra.toString();
        String reversa = new StringBuilder(normal).reverse().toString();

        for (int i = 0; i < palabras.length; i++) {

            String p = palabras[i];

            if ((normal.equals(p) || reversa.equals(p)) && !encontradas.contains(p)) {

                encontradas.add(p);

                for (TextView t : seleccion) {
                    t.setBackgroundColor(colores[i]);
                }

                Toast.makeText(this, "✔ " + p, Toast.LENGTH_SHORT).show();

                reproducirAudio(p); // 🔊 AUDIO AQUÍ

                seleccion.clear();

                return;
            }
        }

        limpiarSeleccion();
    }

    void limpiarSeleccion() {

        for (TextView t : seleccion) {

            if (!esColorFinal(t)) {
                t.setBackgroundColor(Color.parseColor("#1A1A1A"));
            }
        }

        seleccion.clear();
    }

    boolean esColorFinal(TextView t) {

        int color = ((ColorDrawable) t.getBackground()).getColor();

        for (int c : colores) {
            if (color == c) return true;
        }

        return false;
    }

    @Override
    protected void onDestroy() {
        if (mp != null) {
            mp.release();
        }
        super.onDestroy();
    }
}
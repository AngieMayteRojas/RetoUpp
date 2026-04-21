package com.example.retoupp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ClubsActivity extends AppCompatActivity {

    ImageView avatar, btnHomeImg;
    TextView txtPuntos, txtInicio;
    FrameLayout layout;

    int puntos = 0;
    boolean saltando = false;
    boolean jugando = false;
    boolean iniciado = false;

    Handler handler = new Handler();
    String avatarNombre;

    MediaPlayer sonidoGolpe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clubs);

        avatar = findViewById(R.id.avatar);
        txtPuntos = findViewById(R.id.txtPuntos);
        txtInicio = findViewById(R.id.txtInicio);
        layout = findViewById(R.id.layoutJuego);
        btnHomeImg = findViewById(R.id.btnHomeImg);

        // 🔥 RECIBIR AVATAR DESDE INTENT
        avatarNombre = getIntent().getStringExtra("avatar");

        if (avatarNombre == null) {
            avatarNombre = "juanchito";
        }

        aplicarAvatar(avatarNombre);

        sonidoGolpe = MediaPlayer.create(this, R.raw.golpe);

        layout.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {

                if (!iniciado) {
                    iniciarCuentaRegresiva();
                    return true;
                }

                if (!saltando && jugando) {
                    saltar();
                }
            }
            return true;
        });

        btnHomeImg.setOnClickListener(v -> {
            Intent intent = new Intent(this, MapaActivity.class);
            intent.putExtra("avatar", avatarNombre); // 🔥 regresar con avatar
            startActivity(intent);
            finish();
        });

        efectoBoton(btnHomeImg);
    }

    private void aplicarAvatar(String nombre) {
        if ("juanchita".equals(nombre)) {
            avatar.setImageResource(R.drawable.juanchita);
        } else {
            avatar.setImageResource(R.drawable.juanchito);
        }
    }

    private void iniciarCuentaRegresiva() {

        iniciado = true;

        txtInicio.setText("3");
        animarTexto();

        handler.postDelayed(() -> {
            txtInicio.setText("2");
            animarTexto();
        }, 800);

        handler.postDelayed(() -> {
            txtInicio.setText("1");
            animarTexto();
        }, 1600);

        handler.postDelayed(() -> {
            txtInicio.setText("GO!");
            animarTexto();
        }, 2400);

        handler.postDelayed(() -> {
            txtInicio.setVisibility(View.GONE);
            jugando = true;
            generarObstaculos();
        }, 3200);
    }

    private void animarTexto() {
        txtInicio.setScaleX(0.5f);
        txtInicio.setScaleY(0.5f);
        txtInicio.setAlpha(0f);

        txtInicio.animate()
                .scaleX(1.5f)
                .scaleY(1.5f)
                .alpha(1f)
                .setDuration(300)
                .withEndAction(() ->
                        txtInicio.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(200));
    }

    private void saltar() {
        saltando = true;

        avatar.animate()
                .translationY(-300).setDuration(300)
                .withEndAction(() ->
                        avatar.animate()
                                .translationY(0).setDuration(300)
                                .withEndAction(() -> saltando = false));
    }

    private void generarObstaculos() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!jugando) return;

                ImageView obstaculo = new ImageView(getApplicationContext());
                obstaculo.setImageResource(R.drawable.obstaculo);

                FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(100, 100);
                obstaculo.setLayoutParams(params);
                obstaculo.setX(layout.getWidth());
                obstaculo.setY(layout.getHeight() - 200);

                layout.addView(obstaculo);
                moverObstaculo(obstaculo);

                handler.postDelayed(this, 1500);
            }
        }, 1500);
    }

    private void moverObstaculo(ImageView obstaculo) {
        handler.post(new Runnable() {
            @Override
            public void run() {
                if (!jugando) return;

                float x = obstaculo.getX() - 20;
                obstaculo.setX(x);

                if (colisiona(obstaculo)) {

                    if (sonidoGolpe != null) {
                        sonidoGolpe.seekTo(0);
                        sonidoGolpe.start();
                    }

                    jugando = false;

                    handler.postDelayed(() -> {
                        Intent intent = new Intent(ClubsActivity.this, DerriotaActivity.class);
                        intent.putExtra("avatar", avatarNombre);
                        startActivity(intent);
                        finish();
                    }, 300);
                    return;
                }

                if (x < 0) {
                    layout.removeView(obstaculo);
                    puntos += 50;
                    txtPuntos.setText("Puntos: " + puntos);

                    if (puntos >= 200) {
                        jugando = false;

                        Intent intent = new Intent(ClubsActivity.this, VictoriaActivity.class);
                        intent.putExtra("avatar", avatarNombre);
                        startActivity(intent);
                        finish();
                    }
                    return;
                }

                handler.postDelayed(this, 16);
            }
        });
    }

    private boolean colisiona(ImageView obstaculo) {
        return avatar.getX() < obstaculo.getX() + obstaculo.getWidth() &&
                avatar.getX() + avatar.getWidth() > obstaculo.getX() &&
                avatar.getY() < obstaculo.getY() + obstaculo.getHeight() &&
                avatar.getY() + avatar.getHeight() > obstaculo.getY();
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

    @Override
    protected void onDestroy() {
        if (sonidoGolpe != null) {
            sonidoGolpe.release();
        }
        super.onDestroy();
    }
}
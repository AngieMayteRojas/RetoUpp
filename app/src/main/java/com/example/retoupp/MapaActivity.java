package com.example.retoupp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MapaActivity extends AppCompatActivity {

    ImageView avatar, btnSocial;
    TextView txtIndicacion;

    float destinoX, destinoY;
    String avatarSel;
    boolean yaEntro = false;

    View zonaCostos, zonaLaboratorios, zonaClubs, zonaBeneficios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mapa);

        avatar = findViewById(R.id.avatarView);
        btnSocial = findViewById(R.id.btnSocial);
        txtIndicacion = findViewById(R.id.txtIndicacion);

        zonaCostos = findViewById(R.id.zonaCostos);
        zonaLaboratorios = findViewById(R.id.zonaLaboratorios);
        zonaClubs = findViewById(R.id.zonaClubs);
        zonaBeneficios = findViewById(R.id.zonaBeneficios);

        // 🔥 RECIBIR AVATAR
        avatarSel = getIntent().getStringExtra("avatar");
        if (avatarSel == null) avatarSel = "juanchito";

        aplicarAvatar();

        btnSocial.setOnClickListener(v ->
                startActivity(new Intent(this, SocialActivity.class))
        );

        findViewById(R.id.mapaLayout).setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                destinoX = event.getX() - avatar.getWidth() / 2;
                destinoY = event.getY() - avatar.getHeight() / 2;
                moverAvatar();
            }
            return true;
        });
    }

    private void aplicarAvatar() {
        if ("juanchita".equals(avatarSel)) {
            avatar.setImageResource(R.drawable.juanchita);
        } else {
            avatar.setImageResource(R.drawable.juanchito);
        }
    }

    private void abrir(Class<?> clase) {
        yaEntro = true;

        Intent intent = new Intent(this, clase);
        intent.putExtra("avatar", avatarSel); // 🔥 AQUÍ SE ARREGLA TODO

        startActivity(intent);
    }

    private void detectarZona() {
        if (yaEntro) return;

        if (estaDentro(zonaCostos)) abrir(CostosActivity.class);
        else if (estaDentro(zonaLaboratorios)) abrir(LaboratoriosActivity.class);
        else if (estaDentro(zonaClubs)) abrir(ClubsActivity.class);
        else if (estaDentro(zonaBeneficios)) abrir(BeneficiosActivity.class);
    }

    private void moverAvatar() {
        Handler handler = new Handler();

        handler.post(new Runnable() {
            @Override
            public void run() {

                float x = avatar.getX();
                float y = avatar.getY();
                float velocidad = 12;

                if (destinoX > x) x += velocidad;
                if (destinoX < x) x -= velocidad;
                if (destinoY > y) y += velocidad;
                if (destinoY < y) y -= velocidad;

                avatar.setX(x);
                avatar.setY(y);

                if (Math.abs(destinoX - x) > 10 || Math.abs(destinoY - y) > 10) {
                    handler.postDelayed(this, 16);
                } else {
                    avatar.setX(destinoX);
                    avatar.setY(destinoY);
                    detectarZona();
                }
            }
        });
    }

    private boolean estaDentro(View zona) {
        int[] z = new int[2];
        int[] a = new int[2];

        zona.getLocationOnScreen(z);
        avatar.getLocationOnScreen(a);

        return a[0] > z[0] && a[0] < z[0] + zona.getWidth() &&
                a[1] > z[1] && a[1] < z[1] + zona.getHeight();
    }

    @Override
    protected void onResume() {
        super.onResume();
        yaEntro = false;
    }
}
package com.example.kit;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_MOOD = "EXTRA_MOOD";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAlegre = findViewById(R.id.btnAlegre);
        Button btnTriste = findViewById(R.id.btnTriste);
        Button btnEnojado = findViewById(R.id.btnEnojado);
        Button btnCansado = findViewById(R.id.btnCansado);
        Button btnCupones = findViewById(R.id.btnCupones);

        btnAlegre.setOnClickListener(v -> abrirMood("alegre"));
        btnTriste.setOnClickListener(v -> abrirMood("triste"));
        btnEnojado.setOnClickListener(v -> abrirMood("enojado"));
        btnCansado.setOnClickListener(v -> abrirMood("cansado"));
        btnCupones.setOnClickListener(v -> abrirMood("cupones"));
    }

    private void abrirMood(String mood) {
        Intent intent = new Intent(this, MoodActivity.class);
        intent.putExtra(EXTRA_MOOD, mood);
        startActivity(intent);
    }
}

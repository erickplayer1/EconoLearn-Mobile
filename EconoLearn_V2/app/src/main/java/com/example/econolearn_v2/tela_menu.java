package com.example.econolearn_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class tela_menu extends AppCompatActivity {

    TextView txtBoasVindas;

    Button btnQuiz;
    Button btnForca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_menu);

        txtBoasVindas = findViewById(R.id.txtBoasVindas);

        btnQuiz = findViewById(R.id.btnQuiz);
        btnForca = findViewById(R.id.btnForca);

        String nome = getIntent().getStringExtra("nome_usuario");

        txtBoasVindas.setText("Bem-vindo, " + nome);

        // Abre o Quiz
        btnQuiz.setOnClickListener(v -> {

            Intent intent = new Intent(
                    tela_menu.this,
                    tela_quiz.class
            );

            startActivity(intent);

        });

        // Abre a Forca
        btnForca.setOnClickListener(v -> {

            Intent intent = new Intent(
                    tela_menu.this,
                    tela_forca.class
            );

            startActivity(intent);

        });
    }
}
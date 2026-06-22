package com.example.econolearn_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class tela_resultado extends AppCompatActivity {

    TextView txtPontuacao;
    TextView txtDesempenho;

    Button btnJogarNovamente;
    Button btnVoltarMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_resultado);

        txtPontuacao = findViewById(R.id.txtPontuacao);
        txtDesempenho = findViewById(R.id.txtDesempenho);

        btnJogarNovamente = findViewById(R.id.btnJogarNovamente);
        btnVoltarMenu = findViewById(R.id.btnVoltarMenu);

        int pontos = getIntent().getIntExtra("pontuacao", 0);
        int total = getIntent().getIntExtra("total", 0);

        txtPontuacao.setText(pontos + " / " + total);

        int porcentagem = (pontos * 100) / total;

        txtDesempenho.setText(
                "Você acertou " + porcentagem + "% das questões"
        );

        btnJogarNovamente.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            tela_resultado.this,
                            tela_quiz.class
                    );

            startActivity(intent);
            finish();

        });

        btnVoltarMenu.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            tela_resultado.this,
                            tela_menu.class
                    );

            startActivity(intent);
            finish();

        });
    }
}
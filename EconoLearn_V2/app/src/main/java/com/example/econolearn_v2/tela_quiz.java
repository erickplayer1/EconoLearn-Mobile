
package com.example.econolearn_v2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class tela_quiz extends AppCompatActivity {

    TextView txtPergunta, txtProgresso, txtFeedback;
    Button btn1, btn2, btn3, btn4;

    // Instanciamos o nosso gerenciador aqui
    GerenciadorQuiz gerenciador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_quiz);

        txtPergunta = findViewById(R.id.txtPergunta);
        txtProgresso = findViewById(R.id.txtProgresso);
        txtFeedback = findViewById(R.id.txtFeedback);

        btn1 = findViewById(R.id.btnOpcao1);
        btn2 = findViewById(R.id.btnOpcao2);
        btn3 = findViewById(R.id.btnOpcao3);
        btn4 = findViewById(R.id.btnOpcao4);

        // Inicializa a lógica
        gerenciador = new GerenciadorQuiz();
        mostrarPergunta();
    }

    private void mostrarPergunta() {
        pergunta p = gerenciador.getPerguntaAtual();
        if (p == null) return;

        txtProgresso.setText("Pergunta " + (gerenciador.getIndiceAtual() + 1) + " de " + gerenciador.getTotalPerguntas());
        txtPergunta.setText(p.getEnunciado());
        txtFeedback.setText("");

        btn1.setText(p.getAlternativas()[0]);
        btn2.setText(p.getAlternativas()[1]);
        btn3.setText(p.getAlternativas()[2]);
        btn4.setText(p.getAlternativas()[3]);

        habilitarBotoes(true);

        btn1.setOnClickListener(v -> verificarResposta(0));
        btn2.setOnClickListener(v -> verificarResposta(1));
        btn3.setOnClickListener(v -> verificarResposta(2));
        btn4.setOnClickListener(v -> verificarResposta(3));
    }

    private void habilitarBotoes(boolean status) {
        btn1.setEnabled(status);
        btn2.setEnabled(status);
        btn3.setEnabled(status);
        btn4.setEnabled(status);
    }

    private void verificarResposta(int respostaUsuario) {
        pergunta atual = gerenciador.getPerguntaAtual();
        habilitarBotoes(false);

        // Deixamos o gerenciador ditar se está correto ou não
        boolean acertou = gerenciador.verificarResposta(respostaUsuario);

        if (acertou) {
            txtFeedback.setText("✓ Resposta correta!\n\n" + atual.getExplicacao());
        } else {
            txtFeedback.setText("✗ Resposta incorreta!\n\n" + atual.getExplicacao());
        }

        new Handler().postDelayed(() -> {
            gerenciador.avancarPergunta();

            if (gerenciador.temProximaPergunta()) {
                mostrarPergunta();
            } else {
                Intent intent = new Intent(tela_quiz.this, tela_resultado.class);
                intent.putExtra("pontuacao", gerenciador.getPontuacao());
                intent.putExtra("total", gerenciador.getTotalPerguntas());
                startActivity(intent);
                finish();
            }
        }, 3000);
    }
}
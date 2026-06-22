
package com.example.econolearn_v2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class tela_forca extends AppCompatActivity {

    ImageView imgForca;

    TextView txtPalavra;
    TextView txtDica;

    GridLayout gridLetras;

    ArrayList<palavra_forca> palavras;

    String palavraAtual;

    String dicaAtual;

    char[] estado;

    int erros = 0;

    int[] imagens = {
            R.drawable.forca_0,
            R.drawable.forca_1,
            R.drawable.forca_2,
            R.drawable.forca_3,
            R.drawable.forca_4,
            R.drawable.forca_5,
            R.drawable.forca_6,
            R.drawable.forca_7,
            R.drawable.forca_8,
            R.drawable.forca_9,
            R.drawable.forca_10,
            R.drawable.forca_11
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_forca);

        imgForca = findViewById(R.id.imgForca);
        txtPalavra = findViewById(R.id.txtPalavra);
        txtDica = findViewById(R.id.txtDica);
        gridLetras = findViewById(R.id.gridLetras);

        carregarPalavras();

        iniciarJogo();

        criarTeclado();
    }

    private void carregarPalavras() {

        palavras = new ArrayList<>();

        palavras.add(new palavra_forca(
                "SELIC",
                "Taxa básica de juros do Brasil"
        ));

        palavras.add(new palavra_forca(
                "INFLACAO",
                "Aumento geral dos preços"
        ));

        palavras.add(new palavra_forca(
                "TESOURO",
                "Título público vendido pelo governo"
        ));

        palavras.add(new palavra_forca(
                "FII",
                "Fundo de Investimento Imobiliário"
        ));

        palavras.add(new palavra_forca(
                "IPCA",
                "Principal índice de inflação"
        ));

        palavras.add(new palavra_forca(
                "DIVIDENDO",
                "Parte do lucro distribuída aos investidores"
        ));
    }

    private void iniciarJogo() {

        Collections.shuffle(palavras);

        palavraAtual = palavras.get(0).getPalavra();

        dicaAtual = palavras.get(0).getDica();

        txtDica.setText("Dica: " + dicaAtual);

        estado = new char[palavraAtual.length()];

        for(int i = 0; i < estado.length; i++) {

            estado[i] = '_';

        }

        erros = 0;

        imgForca.setImageResource(imagens[0]);

        atualizarPalavra();
    }

    private void atualizarPalavra() {

        String texto = "";

        for(char c : estado) {

            texto += c + " ";

        }

        txtPalavra.setText(texto);
    }


    private void criarTeclado() {

        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        for (int i = 0; i < letras.length(); i++) {

            Button btn = new Button(this);

            String letra = String.valueOf(letras.charAt(i));

            btn.setText(letra);

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = 0;

            params.columnSpec =
                    GridLayout.spec(
                            GridLayout.UNDEFINED,
                            1f
                    );

            btn.setLayoutParams(params);

            btn.setOnClickListener(v -> {

                btn.setEnabled(false);

                verificarLetra(
                        letra.charAt(0)
                );

            });

            gridLetras.addView(btn);
        }
    }

    private void verificarLetra(char letra) {

        boolean acertou = false;

        for(int i = 0; i < palavraAtual.length(); i++) {

            if(palavraAtual.charAt(i) == letra) {

                estado[i] = letra;

                acertou = true;
            }
        }

        if(!acertou) {

            erros++;

            if(erros < imagens.length) {

                imgForca.setImageResource(imagens[erros]);

            }
        }

        atualizarPalavra();

        verificarFim();
    }

    private void verificarFim() {

        if(String.valueOf(estado).equals(palavraAtual)) {

            mostrarDialog(
                    "Parabéns!",
                    "Você acertou a palavra."
            );
        }

        if(erros >= imagens.length - 1) {

            mostrarDialog(
                    "Fim de jogo",
                    "A palavra era: " + palavraAtual
            );
        }
    }

    private void mostrarDialog(String titulo, String mensagem) {

        new AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensagem)
                .setCancelable(false)
                .setPositiveButton(
                        "Jogar novamente",
                        (dialog, which) -> recreate()
                )
                .show();
    }
}
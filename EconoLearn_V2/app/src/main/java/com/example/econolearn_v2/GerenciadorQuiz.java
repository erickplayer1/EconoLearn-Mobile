
package com.example.econolearn_v2;

import java.util.ArrayList;

public class GerenciadorQuiz {

    private ArrayList<pergunta> perguntas;
    private int indiceAtual = 0;
    private int pontuacao = 0;

    // Construtor padrão: carrega as perguntas originais do seu projeto
    public GerenciadorQuiz() {
        this.perguntas = new ArrayList<>();
        carregarPerguntas();
    }

    // Construtor alternativo: EXCLUSIVO para usarmos nos Testes de Unidade (passando perguntas simuladas)
    public GerenciadorQuiz(ArrayList<pergunta> perguntas) {
        this.perguntas = perguntas;
    }

    private void carregarPerguntas() {
        perguntas.add(new pergunta("O que é inflação?", new String[]{"Aumento geral dos preços", "Redução dos salários", "Queda da bolsa", "Aumento de impostos"}, 0, "A inflação representa o aumento contínuo dos preços de bens e serviços."));
        perguntas.add(new pergunta("Qual é a taxa básica de juros do Brasil?", new String[]{"CDI", "IPCA", "Selic", "FGTS"}, 2, "A Selic é a taxa básica de juros da economia brasileira."));
        perguntas.add(new pergunta("O que significa B3?", new String[]{"Banco Central", "Bolsa de Valores Brasileira", "Tesouro Nacional", "Receita Federal"}, 1, "A B3 é a bolsa de valores oficial do Brasil."));
        perguntas.add(new pergunta("O que são FIIs?", new String[]{"Fundos Imobiliários", "Impostos Federais", "Ações do Governo", "Moedas Digitais"}, 0, "FIIs permitem investir em imóveis através de cotas negociadas na bolsa."));
        perguntas.add(new pergunta("O que é um CDB?", new String[]{"Conta bancária", "Investimento de renda fixa", "Imposto", "Ação"}, 1, "CDB é um investmento de renda fixa emitido por bancos."));
        perguntas.add(new pergunta("O que mede o IPCA?", new String[]{"Taxa Selic", "Desemprego", "Inflação", "PIB"}, 2, "O IPCA é o principal índice utilizado para medir a inflação no Brasil."));
    }

    public pergunta getPerguntaAtual() {
        if (indiceAtual < perguntas.size()) {
            return perguntas.get(indiceAtual);
        }
        return null;
    }

    public boolean verificarResposta(int respostaUsuario) {
        pergunta atual = getPerguntaAtual();
        if (atual != null && respostaUsuario == atual.getRespostaCorreta()) {
            pontuacao++;
            return true;
        }
        return false;
    }

    public void avancarPergunta() {
        indiceAtual++;
    }

    public boolean temProximaPergunta() {
        return indiceAtual < perguntas.size();
    }

    // Getters para a Activity e os Testes consultarem o estado
    public int getIndiceAtual() { return indiceAtual; }
    public int getPontuacao() { return pontuacao; }
    public int getTotalPerguntas() { return perguntas.size(); }
}
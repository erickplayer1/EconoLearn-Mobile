package com.example.econolearn_v2;

public class pergunta {

    private String enunciado;
    private String[] alternativas;
    private int respostaCorreta;
    private String explicacao;

    public pergunta(String enunciado,
                    String[] alternativas,
                    int respostaCorreta,
                    String explicacao) {

        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
        this.explicacao = explicacao;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getAlternativas() {
        return alternativas;
    }

    public int getRespostaCorreta() {
        return respostaCorreta;
    }

    public String getExplicacao() {
        return explicacao;
    }
}
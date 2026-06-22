package com.example.econolearn_v2;

import org.junit.Test;
import static org.junit.Assert.*;
        import java.util.ArrayList;

public class GerenciadorQuizTest {

    @Test
    public void verificarResposta_quandoCorreta_deveRetornarTrueEIncrementarPontuacao() {
        // 1. Arrange (Configuração do cenário)
        ArrayList<pergunta> listaMock = new ArrayList<>();
        listaMock.add(new pergunta("O que é inflação?", new String[]{"A", "B"}, 0, "Explicação"));
        GerenciadorQuiz gerenciador = new GerenciadorQuiz(listaMock);

        // 2. Act (Ação)
        boolean resultado = gerenciador.verificarResposta(0); // 0 é a correta

        // 3. Assert (Validação)
        assertTrue(resultado);
        assertEquals(1, gerenciador.getPontuacao());
    }

    @Test
    public void verificarResposta_quandoIncorreta_deveRetornarFalseENaoIncrementarPontuacao() {
        // 1. Arrange
        ArrayList<pergunta> listaMock = new ArrayList<>();
        listaMock.add(new pergunta("O que é inflação?", new String[]{"A", "B"}, 0, "Explicação"));
        GerenciadorQuiz gerenciador = new GerenciadorQuiz(listaMock);

        // 2. Act
        boolean resultado = gerenciador.verificarResposta(1); // Resposta errada

        // 3. Assert
        assertFalse(resultado);
        assertEquals(0, gerenciador.getPontuacao());
    }

    @Test
    public void avancarPergunta_deveModificarOIndiceAtual() {
        // Arrange
        GerenciadorQuiz gerenciador = new GerenciadorQuiz();

        // Act
        gerenciador.avancarPergunta();

        // Assert
        assertEquals(1, gerenciador.getIndiceAtual());
    }

    @Test
    public void temProximaPergunta_deveRetornarFalse_quandoAsPerguntasAcabarem() {
        // Arrange
        ArrayList<pergunta> listaMock = new ArrayList<>();
        listaMock.add(new pergunta("Q1", new String[]{"A"}, 0, "Ex"));
        GerenciadorQuiz gerenciador = new GerenciadorQuiz(listaMock);

        // Act & Assert
        assertTrue(gerenciador.temProximaPergunta());
        gerenciador.avancarPergunta();
        assertFalse(gerenciador.temProximaPergunta());
    }
}
package modelo;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excecao.ExplosaoException;

public class CampoTeste {
    
    private Campo campo;

    @BeforeEach 
    void iniciarCampo() {
        campo = new Campo(3, 3);
    }

    @Test 
    void testeVizinhoRealDistancia1Esquerda(){
        Campo vizinho = new Campo(3, 2);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia1Direita(){
        Campo vizinho = new Campo(3, 4);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia1EmCima(){
        Campo vizinho = new Campo(2, 3);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia1EmBaixo(){
        Campo vizinho = new Campo(4, 3);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia2Quad1(){
        Campo vizinho = new Campo(2, 4);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia2Quad2(){
        Campo vizinho = new Campo(2, 2);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia2Quad3(){
        Campo vizinho = new Campo(4, 2);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoRealDistancia2Quad4(){
        Campo vizinho = new Campo(4, 4);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertTrue(resultado);
    }

    @Test 
    void testeVizinhoFalso(){
        Campo vizinho = new Campo(0, 0);
        boolean resultado = campo.adicionarVizinho(vizinho);

        assertFalse(resultado);
    }

    @Test 
    void testeValorPadraoMarcacao() {
        assertFalse(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacao() {
        campo.alternarMarcacao();
        assertTrue(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacaoDuasChamadas() {
        campo.alternarMarcacao();
        campo.alternarMarcacao();
        assertFalse(campo.isMarcado());
    }

    @Test 
    void testeAbrirNaoMinadoNaoMarcado() {
        assertTrue(campo.abrir());
    }

    @Test 
    void testeAbrirNaoMinadoMarcado() {
        campo.alternarMarcacao();
        assertFalse(campo.abrir());
    }

    @Test 
    void testeAbrirMinadoNaoMarcado() {
        campo.minar();
        assertThrows(ExplosaoException.class, () -> {
            campo.abrir();
        });
    }

    @Test 
    void testeAbrirMinadoMarcado() {
        campo.alternarMarcacao();
        campo.minar();
        assertFalse(campo.abrir());
    }

    @Test 
    void testeAbrirComVizinhos1() {

        Campo vizinho1 = new Campo(2, 2);
        Campo vizinhoDoVizinho1 = new Campo(1, 1);

        campo.adicionarVizinho(vizinho1);
        vizinho1.adicionarVizinho(vizinhoDoVizinho1);

        campo.abrir();

        assertTrue(vizinho1.isAberto() && vizinhoDoVizinho1.isAberto());
    }

    @Test 
    void testeAbrirComVizinhos2() {

        Campo vizinho1 = new Campo(2, 2);
        Campo vizinhoDoVizinho1 = new Campo(1, 1);

        vizinhoDoVizinho1.minar();

        campo.adicionarVizinho(vizinho1);
        vizinho1.adicionarVizinho(vizinhoDoVizinho1);

        campo.abrir();

        assertTrue(vizinho1.isAberto() && vizinhoDoVizinho1.isFechado());
    }

}

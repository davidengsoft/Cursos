package br.com.david.cm.modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CampoTeste {

    private Campo campo;

    @BeforeEach
    void inicializaCampo() {
        campo = new Campo(3,3);
    }

    @Test
    void testeVizinhoDistancia1() {
        Campo vizinho = new Campo(3,2);
        boolean resultado = campo.adicionarVizingo(vizinho);

        assertTrue(resultado);
    }

    @Test
    void testeVizinhoDistancia2() {
        Campo vizinho = new Campo(4,4);
        boolean resultado = campo.adicionarVizingo(vizinho);

        assertTrue(resultado);
    }

    @Test
    void testeNaoVizinho() {
        Campo naoVizinho = new Campo(3,8);
        boolean resultado = campo.adicionarVizingo(naoVizinho);

        assertFalse(resultado);
    }

    @Test
    void testeValorPadraoMarcado() {
        assertFalse(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacao() {
        campo.alternarMarcacao();
        assertTrue(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacaoDuasChamadas(){
        campo.alternarMarcacao();
        campo.alternarMarcacao();
        assertFalse(campo.isMarcado());
    }
}

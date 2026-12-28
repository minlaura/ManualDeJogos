package manualdejogos.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JogoTest {
    private Jogo jogo;

    @BeforeEach
    void prepararDados() {

        jogo = new Jogo("Dead By Daylight", 2.0, 9, 18, Genero.TERROR, true, 10);
    }

    @Test
    void deveAvaliarJogoComNotaValida() {
        jogo.avaliar(4);

        assertEquals(4, jogo.getNotaAvaliacao());
    }

    @Test
    void deveFalharComNotaInvalida() {

        assertFalse(jogo.avaliar(10));
    }
    @Test
    void deveConsiderarJogosComMesmoIdIguais() {

        Jogo jogo1 = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 10);
        Jogo jogo2 = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 10);

        assertTrue(jogo1.equals(jogo2));

    }
    @Test
    void deveConsiderarJogosComIdsDiferentes() {
        Jogo jogo1 = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 10);
        Jogo jogo2 = new Jogo("Terraria", 100, 2, 10, Genero.AVENTURA, true, 10);
        assertFalse(jogo1.equals(jogo2));

    }

    @Test
    void deveRejeitarDescontoInvalidoNoConstrutor() {
        for (double taxa : new double[]{-1, 101, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class,
                    () -> new Jogo("Jogo", 100, 1, 10, Genero.AVENTURA, true, taxa));
        }
    }

    @Test
    void devePreservarDescontoAnteriorQuandoAlteracaoForInvalida() {
        for (double taxa : new double[]{-1, 101, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> jogo.setTaxaDesconto(taxa));
        }
        assertEquals(10.0, jogo.getTaxaDesconto());
    }

    @Test
    void deveAceitarLimitesDeDescontoECalcularPrecoDaDlc() {
        jogo.setTaxaDesconto(0);
        assertEquals(jogo.getPrecoBase(), jogo.calcularPrecoFinal());

        jogo.setTaxaDesconto(100);
        assertEquals(0.0, jogo.calcularPrecoFinal());

        DLC dlc = new DLC("DLC", 70, 2, jogo, 5);
        assertEquals(35.0, dlc.calcularPrecoFinal());
    }
}

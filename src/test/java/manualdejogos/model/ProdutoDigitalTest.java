package manualdejogos.model;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoDigitalTest {

    @Test
    void deveUsarMesmoHashParaProdutosComMesmoId() {
        ProdutoDigital primeiro = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 0);
        ProdutoDigital segundo = new Jogo("Outro nome", 50, 1, 10, Genero.AVENTURA, false, 0);

        assertEquals(primeiro, segundo);
        assertEquals(primeiro.hashCode(), segundo.hashCode());
    }

    @Test
    void deveReconhecerProdutoComMesmoIdEmHashSet() {
        ProdutoDigital primeiro = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 0);
        ProdutoDigital segundo = new Jogo("Outro nome", 50, 1, 10, Genero.AVENTURA, false, 0);

        Set<ProdutoDigital> produtos = new HashSet<>();
        produtos.add(primeiro);

        assertTrue(produtos.contains(segundo));
        assertFalse(produtos.add(segundo));
        assertEquals(1, produtos.size());
    }

    @Test
    void deveConsultarERemoverFavoritoPeloMesmoId() {
        ProdutoDigital primeiro = new Jogo("Minecraft", 100, 1, 10, Genero.AVENTURA, true, 0);
        ProdutoDigital segundo = new Jogo("Outro nome", 50, 1, 10, Genero.AVENTURA, false, 0);
        Usuario usuario = new Usuario("Teste", 20, 500);

        usuario.favoritarProduto(primeiro);
        assertTrue(usuario.estaFavoritado(segundo));
        usuario.desfavoritarProduto(segundo);
        assertFalse(usuario.estaFavoritado(primeiro));
    }

    @Test
    void deveRejeitarPrecosBaseInvalidosEmJogosEDlcs() {
        Jogo jogoBase = new Jogo("Base", 100, 1, 10, Genero.AVENTURA, true, 0);

        for (double preco : new double[]{-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class,
                    () -> new Jogo("Jogo", preco, 2, 10, Genero.AVENTURA, true, 0));
            assertThrows(IllegalArgumentException.class,
                    () -> new DLC("DLC", preco, 3, jogoBase, 5));
        }
    }

    @Test
    void devePermitirProdutosGratuitos() {
        Jogo jogo = new Jogo("Gratuito", 0, 1, 10, Genero.AVENTURA, true, 0);
        DLC dlc = new DLC("DLC gratuita", 0, 2, jogo, 5);

        assertEquals(0.0, jogo.calcularPrecoFinal());
        assertEquals(0.0, dlc.calcularPrecoFinal());
    }
}

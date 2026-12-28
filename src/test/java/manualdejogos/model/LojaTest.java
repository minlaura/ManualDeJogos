package manualdejogos.model;

import manualdejogos.demo.DadosIniciais;
import manualdejogos.exception.ProdutoJaCadastrado;
import manualdejogos.exception.ProdutoNaoEncontradoException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LojaTest {
    private Loja loja;

    @BeforeEach
    void prepararDadosLoja() {
        loja = DadosIniciais.criarLoja();
    }

    private Jogo criarJogo(String nome, double preco, int id) {
        return new Jogo(
                nome,
                preco,
                id,
                10,
                Genero.AVENTURA,
                true,
                0
        );
    }

    private DLC criarDlc(
            String nome,
            double preco,
            int id,
            Jogo jogoBase,
            double tamanhoGB) {

        return new DLC(
                nome,
                preco,
                id,
                jogoBase,
                tamanhoGB
        );
    }

    @Test
    void deveBuscarProdutoPorId() {
        ProdutoDigital produtoPorId = loja.buscarPorId(1);

        assertEquals(1, produtoPorId.getId());
    }

    @Test
    void deveLancarExcecaoAoBuscarProdutoInexistente() {

        assertThrows(
                ProdutoNaoEncontradoException.class,
                () -> loja.buscarPorId(999)
        );

    }

    @Test
    void deveBuscarProdutoPorNome() {
        ProdutoDigital produtoPorNome = loja.buscarPorNome("Minecraft");
        assertEquals("Minecraft", produtoPorNome.getNome());
    }

    @Test
    void deveBuscarProdutosPorFaixaDePreco() {
        List<ProdutoDigital> produtosPorFaixa = loja.buscarProdutoPorFaixaDePreco(10, 80);
        assertEquals(3, produtosPorFaixa.size());

    }

    @Test
    void deveRemoverProduto() {
        loja.removerProduto("Minecraft");

        assertThrows(
                ProdutoNaoEncontradoException.class,
                () -> loja.buscarPorNome("Minecraft")
        );
    }

    @Test
    void deveBuscarJogosPorGenero() {
        List<ProdutoDigital> produtosPorGenero = loja.buscarPorGenero(Genero.AVENTURA);
        assertEquals(2, produtosPorGenero.size());

        ProdutoDigital produto = loja.buscarPorNome("Minecraft");
        assertTrue(produtosPorGenero.contains(produto));
    }

    @Test
    void deveAlterarNomeDoProduto() {
        Jogo jogo = new Jogo("Nome Antigo", 10, 50, 10, Genero.AVENTURA, true, 10);
        loja.adicionarProduto(jogo);
        loja.alterarNomeProduto(50, "Novo Nome");
        assertEquals("Novo Nome", jogo.getNome());

    }
    @Test
    void deveRetornarProdutoComMenorPreco(){
        Loja lojaTeste = new Loja("Loja Teste", "123");

        Jogo jogo = criarJogo("Jogo Teste", 50, 7);
        Jogo jogoMaisBarato = criarJogo("MaisBarato", 20, 9);
        lojaTeste.adicionarProduto(jogo);
        lojaTeste.adicionarProduto(jogoMaisBarato);

        List <ProdutoDigital> resultado = lojaTeste.buscarProdutosMaisBaratos();

        assertEquals(1, resultado.size());
        assertTrue(resultado.contains(jogoMaisBarato));

    }

    @Test
    void deveRetornarJogoEDlcEmpatadosNoMenorPreco() {

        Loja lojaTeste = new Loja("Loja Teste", "123");

        Jogo jogo = criarJogo("Jogo Teste", 50, 7);

        DLC dlc = criarDlc(
                "DLC Teste", 50, 2, jogo, 5
        );

        lojaTeste.adicionarProduto(jogo);
        lojaTeste.adicionarProduto(dlc);

        List<ProdutoDigital> resultado =
                lojaTeste.buscarProdutosMaisBaratos();

        assertEquals(2, resultado.size());
        assertTrue(resultado.contains(jogo));
        assertTrue(resultado.contains(dlc));
    }

    @Test
    void deveLancarExcecaoQuandoCatalogoEstiverVazio() {

        Loja lojaTeste = new Loja("Loja Teste", "123");

        assertThrows(
                ProdutoNaoEncontradoException.class,
                () -> lojaTeste.buscarProdutosMaisBaratos()
        );
    }
    @Test
    void deveImpedirCadastroDeProdutosComMesmoId() {
        Jogo jogoComMesmoId = criarJogo("Minecraft", 10, 111);
        Jogo jogoComMesmoId2 = criarJogo("Terraria", 10, 111);
        loja.adicionarProduto(jogoComMesmoId);

        assertThrows(ProdutoJaCadastrado.class,
                () -> loja.adicionarProduto(jogoComMesmoId2));

        ProdutoDigital produto= loja.buscarPorId(111);

        assertSame(jogoComMesmoId, produto);

    }

    @Test
    void deveListarCatalogoSemPermitirAlteracaoDaColecao() {
        List<ProdutoDigital> produtos = loja.listarCatalogo();
        ProdutoDigital minecraft = loja.buscarPorId(1);

        assertTrue(produtos.contains(minecraft));
        assertThrows(UnsupportedOperationException.class, () -> produtos.remove(minecraft));
        assertSame(minecraft, loja.buscarPorId(1));
    }

    @Test
    void deveRetornarCopiaDoCatalogo() {
        List<ProdutoDigital> produtos = loja.listarCatalogo();

        loja.adicionarProduto(criarJogo("Novo Jogo", 20, 100));

        assertEquals(produtos.size() + 1, loja.listarCatalogo().size());
        assertFalse(produtos.contains(loja.buscarPorId(100)));
    }
}

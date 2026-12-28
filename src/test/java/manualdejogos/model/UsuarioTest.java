package manualdejogos.model;

import manualdejogos.demo.DadosIniciais;
import manualdejogos.exception.IdadeInsuficienteException;
import manualdejogos.exception.JogoBaseNaoEncontradoException;
import manualdejogos.exception.ProdutoJaAdquiridoException;
import manualdejogos.exception.ProdutoJaNoCarrinhoException;
import manualdejogos.exception.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    private Usuario usuario;
    private Loja loja;

    @BeforeEach
    void prepararDados() {
        usuario = new Usuario("Teste", 20, 500.0);
        loja = DadosIniciais.criarLoja();

    }

    @Test
    void deveAdicionarSaldo() {
        usuario.adicionarSaldo(100.0);
        assertEquals(600.0, usuario.getSaldo());
    }

    @Test
    void deveFavoritarProduto() {
        ProdutoDigital produto = loja.buscarPorNome("Minecraft");
        usuario.favoritarProduto(produto);
        assertTrue(usuario.estaFavoritado(produto));
    }

    @Test
    void deveDesfavoritarProduto() {
        ProdutoDigital produto = loja.buscarPorNome("Minecraft");

        usuario.favoritarProduto(produto);
        usuario.desfavoritarProduto(produto);

        assertFalse(usuario.estaFavoritado(produto));
    }

    @Test
    void deveCalcularTotalDoCarrinho() {

        Usuario usuario1 = new Usuario("User Teste", 18, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Minecraft");
        ProdutoDigital jogo2 = loja.buscarPorNome("Cyberpunk 2077");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.adicionarProdutoAoCarrinho(jogo2);

        double total = usuario1.calcularTotalDoCarrinho();

        assertEquals(230.0, total);
    }

    @Test
    void deveFinalizarCompraDoCarrinho() throws SaldoInsuficienteException, IdadeInsuficienteException, JogoBaseNaoEncontradoException {
        Usuario usuario1 = new Usuario("User Teste", 18, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Minecraft");
        ProdutoDigital jogo2 = loja.buscarPorNome("Cyberpunk 2077");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.adicionarProdutoAoCarrinho(jogo2);
        usuario1.finalizarCompra();

        assertEquals(270.0, usuario1.getSaldo());
        assertTrue(usuario1.possuiProduto(jogo1));
        assertTrue(usuario1.possuiProduto(jogo2));

    }

    @Test
    void deveFalharAoFinalizarCarrinhoPorSaldoInsuficiente() {
        Usuario usuario1 = new Usuario("User Sem Saldo", 18, 100);
        ProdutoDigital jogo1 = loja.buscarPorNome("Minecraft");
        ProdutoDigital jogo2 = loja.buscarPorNome("Cyberpunk 2077");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.adicionarProdutoAoCarrinho(jogo2);

        assertThrows(SaldoInsuficienteException.class,
                () -> usuario1.finalizarCompra()
        );
        assertEquals(100.0, usuario1.getSaldo());
        assertFalse(usuario1.possuiProduto(jogo1));
        assertFalse(usuario1.possuiProduto(jogo2));

    }

    @Test
    void deveFalharAoFinalizarCarrinhoSemJogoBase() {
        Usuario usuario1 = new Usuario("User Teste", 20, 500);
        ProdutoDigital dlc = loja.buscarPorNome("Phantom Liberty");
        usuario1.adicionarProdutoAoCarrinho(dlc);

        assertThrows(JogoBaseNaoEncontradoException.class,
                () -> usuario1.finalizarCompra());

        assertFalse(usuario1.possuiProduto(dlc));
        assertEquals(500.0, usuario1.getSaldo());

    }

    @Test
    void devePermitirDlcQuandoJogoBaseEstiverNoCarrinho() throws SaldoInsuficienteException, IdadeInsuficienteException, JogoBaseNaoEncontradoException {
        Usuario usuario1 = new Usuario("User Teste", 20, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Cyberpunk 2077");
        ProdutoDigital dlcDoJogo1 = loja.buscarPorNome("Phantom Liberty");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.adicionarProdutoAoCarrinho(dlcDoJogo1);
        usuario1.finalizarCompra();

        assertEquals(288.75, usuario1.getSaldo());
        assertTrue(usuario1.possuiProduto(jogo1));
        assertTrue(usuario1.possuiProduto(dlcDoJogo1));

    }

    @Test
    void deveEsvaziarCarrinhoAposFinalizarCompra() throws SaldoInsuficienteException, IdadeInsuficienteException, JogoBaseNaoEncontradoException {
        Usuario usuario1 = new Usuario("User Teste", 18, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Minecraft");
        ProdutoDigital jogo2 = loja.buscarPorNome("Cyberpunk 2077");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.adicionarProdutoAoCarrinho(jogo2);
        usuario1.finalizarCompra();

        assertTrue(usuario1.carrinhoEstaVazio());

    }

    @Test
    void deveFalharAoFinalizarCarrinhoPorIdadeInsuficiente() {

        Usuario usuarioMaisNovo = new Usuario("User Teste", 10, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Cyberpunk 2077");

        usuarioMaisNovo.adicionarProdutoAoCarrinho(jogo1);

        assertThrows(
                IdadeInsuficienteException.class,
                () -> usuarioMaisNovo.finalizarCompra()
        );

        assertAll(
                () -> assertEquals(500.0, usuarioMaisNovo.getSaldo()),
                () -> assertFalse(usuarioMaisNovo.possuiProduto(jogo1))
        );
    }

    @Test
    void deveRemoverProdutoDoCarrinho() {
        Usuario usuario1 = new Usuario("User Teste", 10, 500);
        ProdutoDigital jogo1 = loja.buscarPorNome("Minecraft");
        usuario1.adicionarProdutoAoCarrinho(jogo1);
        usuario1.removerProdutoDoCarrinho(jogo1);

        assertTrue(usuario1.carrinhoEstaVazio());
    }

    @Test
    void devePermitirDlcQuandoUsuarioJaPossuiJogoBase()
            throws SaldoInsuficienteException,
            IdadeInsuficienteException,
            JogoBaseNaoEncontradoException {

        Usuario usuario1 = new Usuario("User Teste", 18, 500);

        ProdutoDigital jogoBase = loja.buscarPorNome("Cyberpunk 2077");
        ProdutoDigital dlcJogoBase = loja.buscarPorNome("Phantom Liberty");

        usuario1.adicionarProdutoAoCarrinho(jogoBase);
        usuario1.finalizarCompra();

        assertTrue(usuario1.possuiProduto(jogoBase));
        assertEquals(350.0, usuario1.getSaldo());

        usuario1.adicionarProdutoAoCarrinho(dlcJogoBase);
        usuario1.finalizarCompra();

        assertTrue(usuario1.possuiProduto(dlcJogoBase));
        assertEquals(288.75, usuario1.getSaldo());
    }

    @Test
    void deveListarBibliotecaSemPermitirAlteracaoDaColecao()
            throws SaldoInsuficienteException, IdadeInsuficienteException, JogoBaseNaoEncontradoException {
        ProdutoDigital jogo = loja.buscarPorId(1);
        List<ProdutoDigital> bibliotecaAntes = usuario.listarBiblioteca();
        usuario.adicionarProdutoAoCarrinho(jogo);
        usuario.finalizarCompra();

        List<ProdutoDigital> biblioteca = usuario.listarBiblioteca();
        assertTrue(bibliotecaAntes.isEmpty());
        assertTrue(biblioteca.contains(jogo));
        assertThrows(UnsupportedOperationException.class, () -> biblioteca.remove(jogo));
        assertTrue(usuario.possuiProduto(jogo));
    }

    @Test
    void deveListarFavoritosSemPermitirAlteracaoDaColecao() {
        ProdutoDigital jogo = loja.buscarPorId(1);
        usuario.favoritarProduto(jogo);
        Set<ProdutoDigital> favoritos = usuario.listarProdutosFavoritos();

        assertTrue(favoritos.contains(jogo));
        assertThrows(UnsupportedOperationException.class, () -> favoritos.remove(jogo));
        usuario.desfavoritarProduto(jogo);
        assertTrue(favoritos.contains(jogo));
        assertTrue(usuario.listarProdutosFavoritos().isEmpty());
    }

    @Test
    void deveAceitarSaldoInicialZero() {
        Usuario novoUsuario = new Usuario("Teste", 18, 0);
        assertEquals(0, novoUsuario.getSaldo());
    }

    @Test
    void deveRejeitarSaldoInicialInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario("Teste", 18, -1));
        assertThrows(IllegalArgumentException.class, () -> new Usuario("Teste", 18, Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Usuario("Teste", 18, Double.POSITIVE_INFINITY));
    }

    @Test
    void deveRejeitarDepositosInvalidosSemAlterarSaldo() {
        assertThrows(IllegalArgumentException.class, () -> usuario.adicionarSaldo(-100));
        assertThrows(IllegalArgumentException.class, () -> usuario.adicionarSaldo(0));
        assertThrows(IllegalArgumentException.class, () -> usuario.adicionarSaldo(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> usuario.adicionarSaldo(Double.POSITIVE_INFINITY));
        assertEquals(500.0, usuario.getSaldo());
    }

    @Test
    void deveRejeitarDepositoQueUltrapassaValorSuportado() {
        Usuario novoUsuario = new Usuario("Teste", 18, Double.MAX_VALUE);

        assertThrows(IllegalArgumentException.class, () -> novoUsuario.adicionarSaldo(Double.MAX_VALUE));
        assertEquals(Double.MAX_VALUE, novoUsuario.getSaldo());
    }

    @Test
    void deveImpedirProdutoDuplicadoNoCarrinho() {
        ProdutoDigital jogo = loja.buscarPorId(1);
        ProdutoDigital outroObjetoComMesmoId = new Jogo("Outro nome", 100, 1, 10, Genero.AVENTURA, true, 20);
        usuario.adicionarProdutoAoCarrinho(jogo);

        assertThrows(ProdutoJaNoCarrinhoException.class,
                () -> usuario.adicionarProdutoAoCarrinho(outroObjetoComMesmoId));
        assertEquals(jogo.calcularPrecoFinal(), usuario.calcularTotalDoCarrinho());
        assertEquals(500.0, usuario.getSaldo());
    }

    @Test
    void deveImpedirCompraDeProdutoQueJaEstaNaBiblioteca()
            throws SaldoInsuficienteException, IdadeInsuficienteException, JogoBaseNaoEncontradoException {
        ProdutoDigital jogo = loja.buscarPorId(1);
        ProdutoDigital outroObjetoComMesmoId = new Jogo("Outro nome", 100, 1, 10, Genero.AVENTURA, true, 20);
        usuario.adicionarProdutoAoCarrinho(jogo);
        usuario.finalizarCompra();

        assertThrows(ProdutoJaAdquiridoException.class,
                () -> usuario.adicionarProdutoAoCarrinho(outroObjetoComMesmoId));
        assertTrue(usuario.carrinhoEstaVazio());
        assertEquals(1, usuario.listarBiblioteca().size());
        assertEquals(420.0, usuario.getSaldo());
    }
}

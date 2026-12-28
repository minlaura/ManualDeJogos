package manualdejogos.demo;

import manualdejogos.exception.IdadeInsuficienteException;
import manualdejogos.exception.JogoBaseNaoEncontradoException;
import manualdejogos.exception.ProdutoNaoEncontradoException;
import manualdejogos.exception.SaldoInsuficienteException;
import manualdejogos.model.Genero;
import manualdejogos.model.Loja;
import manualdejogos.model.ProdutoDigital;
import manualdejogos.model.Usuario;

import java.util.List;
import java.util.Locale;

public final class DemonstracaoLoja {

    private static void titulo(String texto) {
        System.out.println("\n -- " + texto);
    }

    public static void executar() {

        Locale.setDefault(Locale.US);

        Loja loja = DadosIniciais.criarLoja();

        Usuario usuario =
                new Usuario("Minus", 19, 500.0);

        loja.adicionarUsuario(usuario);

        titulo("CATÁLOGO");
        loja.mostrarCatalogoComId();

        titulo("DADOS DO USUÁRIO");
        System.out.println(usuario);

        titulo("BIBLIOTECA");
        usuario.mostrarBiblioteca();

        titulo("BUSCA POR GÊNERO");

        List<ProdutoDigital> produtosAcao =
                loja.buscarPorGenero(Genero.ACAO);

        for (ProdutoDigital produto : produtosAcao) {
            System.out.println(produto);
        }

        titulo("FAVORITOS");

        try {
            ProdutoDigital minecraft =
                    loja.buscarPorNome("Minecraft");

            usuario.favoritarProduto(minecraft);

            usuario.mostrarProdutosFavoritos();

        } catch (ProdutoNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        titulo("PRODUTOS ENTRE R$ 10 E R$ 90");

        List<ProdutoDigital> produtosPorPreco =
                loja.buscarProdutoPorFaixaDePreco(10, 90);

        for (ProdutoDigital produto : produtosPorPreco) {
            System.out.println(produto);
        }

        titulo("COMPRA DE JOGO E DLC");
        demonstrarCompra(loja, usuario);

        titulo("BIBLIOTECA APÓS A COMPRA");
        usuario.mostrarBiblioteca();

        titulo("DADOS ATUALIZADOS DO USUÁRIO");
        System.out.println(usuario);
    }

    private static void demonstrarCompra(Loja loja, Usuario usuario) {
        try {
            usuario.adicionarProdutoAoCarrinho(loja.buscarPorNome("Cyberpunk 2077"));
            usuario.adicionarProdutoAoCarrinho(loja.buscarPorNome("Phantom Liberty"));
            System.out.printf("Total: R$ %.2f%n", usuario.calcularTotalDoCarrinho());
            usuario.finalizarCompra();
            System.out.println("Compra concluída.");
        } catch (ProdutoNaoEncontradoException | SaldoInsuficienteException
                 | IdadeInsuficienteException | JogoBaseNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }
}

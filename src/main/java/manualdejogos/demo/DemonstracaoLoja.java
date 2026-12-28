package manualdejogos.demo;

import manualdejogos.exception.IdadeInsuficienteException;
import manualdejogos.exception.JogoBaseNaoEncontradoException;
import manualdejogos.exception.ProdutoJaAdquiridoException;
import manualdejogos.exception.ProdutoJaNoCarrinhoException;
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
        for (ProdutoDigital produto : loja.listarCatalogo()) {
            System.out.println(produto.getId() + " -> " + produto.getNome());
        }

        titulo("DADOS DO USUÁRIO");
        System.out.println(usuario);

        titulo("BIBLIOTECA");
        mostrarProdutos(usuario.listarBiblioteca());

        titulo("BUSCA POR GÊNERO");

        List<ProdutoDigital> produtosAcao =
                loja.buscarPorGenero(Genero.ACAO);

        mostrarProdutos(produtosAcao);

        titulo("FAVORITOS");

        try {
            ProdutoDigital minecraft =
                    loja.buscarPorNome("Minecraft");

            usuario.favoritarProduto(minecraft);

            mostrarProdutos(usuario.listarProdutosFavoritos());

        } catch (ProdutoNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        titulo("PRODUTOS ENTRE R$ 10 E R$ 90");

        List<ProdutoDigital> produtosPorPreco =
                loja.buscarProdutoPorFaixaDePreco(10, 90);

        mostrarProdutos(produtosPorPreco);

        titulo("COMPRA DE JOGO E DLC");
        demonstrarCompra(loja, usuario);

        titulo("BIBLIOTECA APÓS A COMPRA");
        mostrarProdutos(usuario.listarBiblioteca());

        titulo("DADOS ATUALIZADOS DO USUÁRIO");
        System.out.println(usuario);
    }

    private static void mostrarProdutos(Iterable<ProdutoDigital> produtos) {
        for (ProdutoDigital produto : produtos) {
            System.out.println(produto);
        }
    }

    private static void demonstrarCompra(Loja loja, Usuario usuario) {
        try {
            usuario.adicionarProdutoAoCarrinho(loja.buscarPorNome("Cyberpunk 2077"));
            usuario.adicionarProdutoAoCarrinho(loja.buscarPorNome("Phantom Liberty"));
            System.out.printf("Total: R$ %.2f%n", usuario.calcularTotalDoCarrinho());
            usuario.finalizarCompra();
            System.out.println("Compra concluída.");
        } catch (ProdutoNaoEncontradoException | SaldoInsuficienteException
                 | IdadeInsuficienteException | JogoBaseNaoEncontradoException | ProdutoJaAdquiridoException | ProdutoJaNoCarrinhoException e) {
            System.out.println(e.getMessage());
        }
    }
}

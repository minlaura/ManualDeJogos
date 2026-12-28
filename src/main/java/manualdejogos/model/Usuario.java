package manualdejogos.model;

import manualdejogos.exception.IdadeInsuficienteException;
import manualdejogos.exception.JogoBaseNaoEncontradoException;
import manualdejogos.exception.ProdutoJaAdquiridoException;
import manualdejogos.exception.ProdutoJaNoCarrinhoException;
import manualdejogos.exception.SaldoInsuficienteException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Representa um usuário da plataforma.
 *
 * Um usuário possui informações pessoais,
 * saldo disponível e uma biblioteca de
 * produtos adquiridos.
 *
 * Também é responsável por realizar compras
 * e gerenciar sua biblioteca.
 */
public class Usuario {

    private String nome;
    private int idade;
    private double saldo;

    private final List<ProdutoDigital> carrinho = new ArrayList<>();
    private final List<ProdutoDigital> biblioteca = new ArrayList<>();
    private final Set<ProdutoDigital> produtosFavoritos = new HashSet<>();

    public Usuario(String nome, int idade, double saldo) {
        if (!Double.isFinite(saldo) || saldo < 0) {
            throw new IllegalArgumentException("Saldo inicial deve ser finito e não negativo.");
        }
        this.nome = nome;
        this.idade = idade;
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getSaldo() {
        return saldo;
    }

    public void alterarNome(String novoNome) {
        this.nome = novoNome;
    }

    public void adicionarSaldo(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Valor do depósito deve ser finito e positivo.");
        }

        double novoSaldo = saldo + valor;
        if (!Double.isFinite(novoSaldo)) {
            throw new IllegalArgumentException("O saldo ultrapassaria o valor suportado.");
        }

        saldo = novoSaldo;
    }

    public boolean estaFavoritado(ProdutoDigital produto) {
        return produtosFavoritos.contains(produto);
    }

    /**
     * Verifica se o usuário possui um produto em sua biblioteca.
     *
     * @param produto produto a ser verificado
     * @return true se o produto estiver na biblioteca
     */
    public boolean possuiProduto(ProdutoDigital produto) {
        return biblioteca.contains(produto);
    }

    /**
     * Valida as regras necessárias para a compra de um produto.
     */
    private void validarProdutoParaCompra(
            ProdutoDigital produto,
            List<ProdutoDigital> produtosDaCompra)
            throws IdadeInsuficienteException,
            JogoBaseNaoEncontradoException {

        if (produto instanceof RestricaoEtaria restricao) {
            if (idade < restricao.getIdadeRecomendada()) {
                throw new IdadeInsuficienteException();
            }
        }

        if (produto instanceof DLC dlc) {
            if (!possuiProduto(dlc.getJogoBase())
                    && !produtosDaCompra.contains(dlc.getJogoBase())) {

                throw new JogoBaseNaoEncontradoException();
            }
        }
    }

    /**
     * Calcula o valor total de uma lista de produtos.
     */
    private double calcularTotal(List<ProdutoDigital> produtos) {

        return produtos.stream()
                .map(produto -> produto.calcularPrecoFinal())
                .reduce(0.0, (soma, valor) -> soma + valor);
    }

    /**
     * Centraliza a lógica de compra.
     */
    private void realizarCompra(List<ProdutoDigital> produtos)
            throws SaldoInsuficienteException,
            IdadeInsuficienteException,
            JogoBaseNaoEncontradoException {

        // Primeiro valida todos os produtos.
        for (ProdutoDigital produto : produtos) {
            validarProdutoParaCompra(produto, produtos);
        }

        double total = calcularTotal(produtos);

        if (saldo < total) {
            throw new SaldoInsuficienteException();
        }

        // Só altera o usuário depois que todas as validações passaram.
        saldo -= total;
        biblioteca.addAll(produtos);
    }

    /**
     * Retorna uma cópia não modificável dos produtos adquiridos.
     */
    public List<ProdutoDigital> listarBiblioteca() {
        return List.copyOf(biblioteca);
    }

    public void favoritarProduto(ProdutoDigital produto) {
        produtosFavoritos.add(produto);
    }

    public void desfavoritarProduto(ProdutoDigital produto) {
        produtosFavoritos.remove(produto);
    }

    /**
     * Retorna uma cópia não modificável dos favoritos.
     */
    public Set<ProdutoDigital> listarProdutosFavoritos() {
        return Set.copyOf(produtosFavoritos);
    }

    // CARRINHO DE COMPRAS

    public boolean carrinhoEstaVazio() {
        return carrinho.isEmpty();
    }

    public void adicionarProdutoAoCarrinho(ProdutoDigital produto) {
        if (possuiProduto(produto)) {
            throw new ProdutoJaAdquiridoException();
        }

        if (carrinho.contains(produto)) {
            throw new ProdutoJaNoCarrinhoException();
        }

        carrinho.add(produto);
    }

    public void removerProdutoDoCarrinho(ProdutoDigital produto) {
        carrinho.remove(produto);
    }

    public double calcularTotalDoCarrinho() {
        return calcularTotal(carrinho);
    }

    public void finalizarCompra()
            throws SaldoInsuficienteException,
            IdadeInsuficienteException,
            JogoBaseNaoEncontradoException {

        realizarCompra(carrinho);
        carrinho.clear();
    }

    @Override
    public String toString() {
        return "Usuario {"
                + "\nNome: " + nome
                + "\nIdade: " + idade
                + "\nSaldo da conta: R$ " + String.format("%.2f", saldo)
                + "\n}";
    }
}

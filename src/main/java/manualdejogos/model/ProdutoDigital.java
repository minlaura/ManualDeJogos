package manualdejogos.model;

/**
 * Representa um produto disponível para compra.
 *
 * Classe base para todos os produtos do sistema,
 * armazena as informações comuns: nome, preço base e identificador.
 *
 * Cada produto deve implementar sua própria regra de cálculo do preço final.
 *
 */

public abstract class ProdutoDigital {
    private String nome;
    private double precoBase;
    private final int id;

    public ProdutoDigital(String nome, double precoBase, int id) {
        if (!Double.isFinite(precoBase) || precoBase < 0) {
            throw new IllegalArgumentException("Preço base deve ser finito e não negativo.");
        }
        this.nome = nome;
        this.precoBase = precoBase;
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    // LOJA
    public void alterarNome(String novoNome) {
        this.nome = novoNome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public int getId() {
        return id;
    }

    /**
     * Cada classe derivada aplica a sua própria regra de cálculo, considerando descontos/valores específicos.
     *
     * @return preço final do produto
     */
    public abstract double calcularPrecoFinal();

    @Override
    public String toString() {
        return "Produto Digital = "
                + "\nID: " + id
                + "\nNome: " + nome
                + "\nPreço Base: R$ " + String.format("%.2f", precoBase)
                + "\nPreço Final: R$ " + String.format("%.2f", calcularPrecoFinal());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;

        }
        if (!(obj instanceof ProdutoDigital produto)) {
            return false;

        }
        return this.getId() == produto.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

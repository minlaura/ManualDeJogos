package manualdejogos.model;

/**
 * Representa um jogo com gênero, classificação indicativa, multiplayer e avaliação.
 */
public class Jogo extends ProdutoDigital implements RestricaoEtaria, Avaliavel {
    private int idadeRecomendada;
    private Genero genero;
    private boolean multiplayer;
    private double taxaDesconto;
    private int notaAvaliacao;

    public Jogo(String nome, double precoBase, int id, int idadeRecomendada, Genero genero, boolean multiplayer, double taxaDesconto) {
        super(nome, precoBase, id);
        this.idadeRecomendada = idadeRecomendada;
        this.genero = genero;
        this.multiplayer = multiplayer;
        validarTaxaDesconto(taxaDesconto);
        this.taxaDesconto = taxaDesconto;

    }
    @Override
    public int getIdadeRecomendada() {
        return idadeRecomendada;
    }

    public void setIdadeRecomendada(int idadeRecomendada) {
        this.idadeRecomendada = idadeRecomendada;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public boolean isMultiplayer() {
        return multiplayer;
    }

    public void setMultiplayer(boolean multiplayer) {
        this.multiplayer = multiplayer;
    }

    public double getTaxaDesconto() {
        return taxaDesconto;
    }

    public void setTaxaDesconto(double taxaDesconto) {
        validarTaxaDesconto(taxaDesconto);
        this.taxaDesconto = taxaDesconto;
    }

    private static void validarTaxaDesconto(double taxaDesconto) {
        if (!Double.isFinite(taxaDesconto) || taxaDesconto < 0 || taxaDesconto > 100) {
            throw new IllegalArgumentException("Taxa de desconto deve estar entre 0 e 100.");
        }
    }

    public int getNotaAvaliacao() {
        return notaAvaliacao;

    }

    @Override
    public boolean avaliar(int nota) {
        if (nota >= 1 && nota <= 5) {
            this.notaAvaliacao = nota;
            return true;

        }
        return false;
    }

    /**
     * Calcula o preço final aplicando a taxa de desconto do jogo.
     * @return preço final do jogo
     */
    @Override
    public double calcularPrecoFinal() {
        double desconto = (getTaxaDesconto() / 100) * getPrecoBase();
        return getPrecoBase() - desconto;
    }

    @Override

    public String toString() {
        return super.toString() + "\nIdade: " + idadeRecomendada + "\nGênero: " + getGenero() + "\nMultiplayer: " + (isMultiplayer() ? "Sim" : "Não") + "\nTaxa de Desconto: " + getTaxaDesconto() + "%";
    }
}

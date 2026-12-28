package manualdejogos.exception;

public class ProdutoJaNoCarrinhoException extends RuntimeException {
    public ProdutoJaNoCarrinhoException() {
        super("O produto já está no carrinho.");
    }
}

package manualdejogos.exception;

public class ProdutoJaAdquiridoException extends RuntimeException {
    public ProdutoJaAdquiridoException() {
        super("O produto já está na biblioteca do usuário.");
    }
}

package manualdejogos.exception;

public class ProdutoJaCadastrado extends RuntimeException {
    public ProdutoJaCadastrado(){
        super("Produto já cadastrado");
    }
}

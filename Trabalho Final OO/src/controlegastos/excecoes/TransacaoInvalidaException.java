package controlegastos.excecoes;

public class TransacaoInvalidaException extends Exception {
    public TransacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}

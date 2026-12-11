package br.ufjf.oficinadeandroides.excecao;

/**
 * Exceção base de todos os erros previstos pelo sistema da oficina.
 *
 * @author Caio Bertelli
 */
public class OficinaException extends Exception {

    public OficinaException(String mensagem) {
        super(mensagem);
    }
}

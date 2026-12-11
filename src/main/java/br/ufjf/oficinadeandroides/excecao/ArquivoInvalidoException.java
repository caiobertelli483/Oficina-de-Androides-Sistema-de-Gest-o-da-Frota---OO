package br.ufjf.oficinadeandroides.excecao;

/**
 * Lançada quando um arquivo CSV não pode ser lido.
 *
 * @author Caio Bertelli
 */
public class ArquivoInvalidoException extends OficinaException {

    public ArquivoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

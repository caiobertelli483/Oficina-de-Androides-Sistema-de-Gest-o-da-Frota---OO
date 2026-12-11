package br.ufjf.oficinadeandroides.excecao;

/**
 * Lançada quando um androide desativado (Integridade = 0) tenta realizar uma atividade.
 *
 * @author Caio Bertelli
 */
public class AndroideDesativadoException extends OficinaException {

    public AndroideDesativadoException(String mensagem) {
        super(mensagem);
    }
}

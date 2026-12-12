package br.ufjf.oficinadeandroides.excecao;

/**
 * Lançada quando o androide não cumpre os requisitos de uma atividade.
 *
 * @author Caio Bertelli
 */
public class RequisitoAtividadeException extends OficinaException {

    public RequisitoAtividadeException(String mensagem) {
        super(mensagem);
    }
}

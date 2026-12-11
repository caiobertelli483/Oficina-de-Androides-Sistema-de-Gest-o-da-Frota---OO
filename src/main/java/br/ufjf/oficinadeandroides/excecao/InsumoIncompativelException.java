package br.ufjf.oficinadeandroides.excecao;

/**
 * Lançada quando o insumo escolhido não é compatível com o modelo do androide.
 *
 * @author Caio Bertelli
 */
public class InsumoIncompativelException extends OficinaException {

    public InsumoIncompativelException(String mensagem) {
        super(mensagem);
    }
}

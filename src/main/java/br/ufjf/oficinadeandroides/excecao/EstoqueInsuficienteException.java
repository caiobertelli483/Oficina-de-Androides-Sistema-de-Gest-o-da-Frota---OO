package br.ufjf.oficinadeandroides.excecao;

/**
 * Lançada quando não há unidades do insumo no almoxarifado.
 *
 * @author Caio Bertelli
 */
public class EstoqueInsuficienteException extends OficinaException {

    public EstoqueInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

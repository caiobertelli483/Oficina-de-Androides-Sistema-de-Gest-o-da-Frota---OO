/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufjf.oficinadeandroides.habilidade;

import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.excecao.RequisitoAtividadeException;

/**
 * Habilidade especial de androides que aprendem sozinhos em simulação
 * (Falcão Orbital).
 * 
 * <p>Só pode ser usada uma vez por faixa de 10 níveis (0-9, 10-19,
 * 20-29, ...). O controle dessa trava é responsabilidade da classe
 * que implementa a interface, pois interfaces não guardam estado.</p>
 * 
 * @author Davi Souza Mostaro
 */

public interface Autodidata {
    void aprenderPorReforco() throws AndroideDesativadoException, RequisitoAtividadeException;
}

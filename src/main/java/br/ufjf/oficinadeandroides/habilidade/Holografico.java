/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufjf.oficinadeandroides.habilidade;

import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;

/**
 * Habilidade especial do modelo Holo.
 * 
 * <p>Usar a habilidade exige androide ativo (Integridade maior que 0) e 
 * conta como uma atividade para a passagem do tempo.</p>
 * 
 * @author Davi Souza Mostaro
 */

public interface Holografico {
    void projetarHolograma() throws AndroideDesativadoException;
}

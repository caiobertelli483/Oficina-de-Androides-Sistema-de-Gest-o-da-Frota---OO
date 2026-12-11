/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

/**
 * Contrato comum para os enumeradores que representam os estados
 * dos atributos de um androide.
 * 
 * @author Heitor Tetzner Pereira
 */
public interface EstadoAtributo {

    String getDescricao();

    default String formatarComValor(int valor) {
        return getDescricao() + " (" + valor + ")";
    }
}
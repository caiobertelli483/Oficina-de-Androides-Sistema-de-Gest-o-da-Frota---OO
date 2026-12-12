/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;
/**
 * Representa os estados de carga da bateria de um androide.
 * 
 * @author Heitor Tetzner Pereira
 */
public enum EstadoBateria implements EstadoAtributo {
    CARREGADO("Carregado"),
    BATERIA_BAIXA("Bateria Baixa");

    private final String descricao;

    EstadoBateria(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

/**
 * Representa os estados de lubrificação das articulações de um androide.
 * 
 * @author Heitor Tetzner Pereira
 */
public enum EstadoLubrificacao implements EstadoAtributo {
    LUBRIFICADO("Lubrificado"),
    RESSECADO("Ressecado");

    private final String descricao;

    EstadoLubrificacao(String descricao) {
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
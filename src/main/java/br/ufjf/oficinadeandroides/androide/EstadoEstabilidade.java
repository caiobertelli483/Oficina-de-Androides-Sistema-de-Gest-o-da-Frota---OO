/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

/**
 * Representa os estados de estabilidade de software e IA de um androide.
 * 
 * @author Heitor Tetzner Pereira
 */
public enum EstadoEstabilidade implements EstadoAtributo {
    ESTAVEL("Estável"),
    INSTAVEL("Instável");

    private final String descricao;

    EstadoEstabilidade(String descricao) {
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
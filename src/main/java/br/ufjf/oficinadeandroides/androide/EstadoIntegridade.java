/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

/**
 * Representa os possíveis estados de integridade de um androide.
 * @author Heitor Tetzner Pereira
 */
public enum EstadoIntegridade implements EstadoAtributo {
    OPERACIONAL("Operacional"),
    ATENCAO("Atenção"),
    CRITICO("Crítico"),
    DESATIVADO("Desativado");

    private final String descricao;

    EstadoIntegridade(String descricao) {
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
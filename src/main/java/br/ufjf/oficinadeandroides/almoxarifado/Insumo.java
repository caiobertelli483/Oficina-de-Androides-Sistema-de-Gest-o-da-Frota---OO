/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.almoxarifado;

/**
 *
 * @author heitortp
 */
public enum Insumo {
    OLEO_SINTETICO(20),
    OLEO_AVIACAO(35),
    LUBRIFICANTE_GRAFITE(20),
    OLEO_SILICONE(35),
    GRAXA_LITIO(20),
    GRAXA_ALTA_PRESSAO(35),
    KIT_MANUTENCAO(50);
    
    private int bonusLubrificacao;
    
    Insumo(int bonusLubrificacao){
        this.bonusLubrificacao = bonusLubrificacao;
    }
    
    public int getBonusLubrificacao(){
        return bonusLubrificacao;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.ufjf.oficinadeandroides.almoxarifado;

/**
 * Insumos de lubrificação guardados no almoxerifado da oficina.
 * Cada insumo informa quantos pontos de Lubrificação acrescenta ao androide que o utiliza.
 * 
 * <p>A compatibilidade entre insumo e modelo de androide é decidida por cada modelo, póis não é herdada entre modelos
 * (por exemplo, o Falcão Orbital não pode usar Óleo Sintético Leve, embora seja um Falcão).</p>
 * 
 * @author Davi Souza Mostaro
 */
public enum Insumo {
    OLEO_SINTETICO(20),
    OLEO_AVIACAO(35),
    LUBRIFICANTE_GRAFITE(20),
    OLEO_SILICONE(35),
    GRAXA_LITIO(20),
    GRAXA_ALTA_PRESSAO(35),
    KIT_MANUTENCAO(50);
    
    private final int bonusLubrificacao;
    
    Insumo(int bonusLubrificacao){
        this.bonusLubrificacao = bonusLubrificacao;
    }
    
    public int getBonusLubrificacao(){
        return bonusLubrificacao;
    }
}

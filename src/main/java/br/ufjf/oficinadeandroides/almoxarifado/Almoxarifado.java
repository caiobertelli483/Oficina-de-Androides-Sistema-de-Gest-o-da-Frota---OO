/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.almoxarifado;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author heitortp
 */
public class Almoxarifado {
    private Map<Insumo, Integer> estoque = new HashMap<>();
    
    public void retirar(Insumo insumo){
        int qtd = getQuantidade(insumo);
        
        if(qtd > 0){
            estoque.replace(insumo, qtd - 1);
        }
    }
    
    public void repor(){
        for(Map.Entry<Insumo, Integer> entrada : estoque.entrySet()){
            if(entrada.getValue() < 3){
                entrada.setValue(entrada.getValue() + 5);
            }
        }
    }
    
    public int getQuantidade(Insumo insumo){
        if(estoque.containsKey(insumo)){
            return estoque.get(insumo);
        }
        else {
            return 0;
        }
    }
    
    public void definirQuantidade(Insumo insumo, int qtd){
        estoque.put(insumo, qtd);
    }
}

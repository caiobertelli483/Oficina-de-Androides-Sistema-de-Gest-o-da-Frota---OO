/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.almoxarifado;

import java.util.EnumMap;
import java.util.Map;
import br.ufjf.oficinadeandroides.excecao.EstoqueInsuficienteException;

/**
 * Almoxerifado da oficina: guarda a quantidade disponível de cada
 * {@link Insumo} usado na lubrificação dos androides.
 * 
 * <p>Todo insumo começa com 0 unidade. As quantidades iniciais são 
 * carregadas de {@code dados/estoque.csv} por meio de
 * {@link #definirQuantidade(Insumo, int)}.</p>
 * 
 * @author Davi Souza Mostaro
 */
public class Almoxarifado {
    private static final int LIMITE_REPOSICAO = 3;
    private static final int QUANTIDADE_REPOSTA = 5;
    
    private final Map<Insumo, Integer> estoque = new EnumMap<>(Insumo.class);
    
    public Almoxarifado(){
        for (Insumo insumo : Insumo.values()){
            estoque.put(insumo, 0);
        }
    }
    
    public void retirar(Insumo insumo) throws EstoqueInsuficienteException{
        int qtd = getQuantidade(insumo);
        
        if(qtd <= 0){
            throw new EstoqueInsuficienteException("Não há unidades de " + insumo + " no almoxarifado.");
        }
        estoque.put(insumo, qtd - 1);
    }
    
    public void repor(){
        for(Insumo insumo : Insumo.values()){
            int quantidade = getQuantidade(insumo);
            if(quantidade < LIMITE_REPOSICAO){
                estoque.put(insumo, quantidade + QUANTIDADE_RESPOSTA);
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
        if(qtd < 0){
            throw new IllegalArgumentException("A quantidade de " + insumo + " não pode ser negativa.");
        }
        estoque.put(insumo, qtd);
    }
}

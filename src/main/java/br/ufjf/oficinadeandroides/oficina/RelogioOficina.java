/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.oficina;

/**
 * Controla a passagem de tempo na oficina.
 * 
 * <p>Cada atividade realizada com sucesso consome uma unidade de tempo, e 
 * {@value #UNIDADES_POR_TURNO} unidades formam um turno. Esta classe apenas 
 * conta o tempo e avisa quando um turno termina; quem aplica o desgaste 
 * natural nos androides ativos é a classe que a utiliza.</p>
 * 
 * @author Davi Souza Mostaro
 */

public class RelogioOficina {
    public static final int UNIDADES_POR_TURNO = 5;
    
    private int turnoAtual;
    private int unidadesNoTurno;
    
    public RelogioOficina(){
        this.turnoAtual = 1;
        this.unidadesNoTurno = 0;
    }
    
    public boolean avancarUnidadeTempo(){
        unidadesNoTurno++;
        if(unidadesNoTurno >= UNIDADES_POR_TURNO){
            unidadesNoTurno = 0;
            turnoAtual++;
            return true;
        }
        return false;
    }
    
    public int getTurnoAtual(){
        return turnoAtual;
    }
    
    public int getUnidadesNoTurno(){
        return unidadesNoTurno;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.oficina;

public class RelogioOficina {
    public static final int UNIDADES_POR_TURNO = 5;
    
    private int turnoAtual;
    private int unidadesNoTurno;
    
    public RelogioOficina(){
        this.turnoAtual = 1;
        this.unidadesNoTurno = 0;
    }
    
    public boolean avancarUnidade(){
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

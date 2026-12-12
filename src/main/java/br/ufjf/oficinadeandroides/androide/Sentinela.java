/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;

/**
 *
 * @author Davi Souza Mostaro
 */
public class Sentinela extends Androide {
    public Sentinela(String nome, int idade){
        super(nome, idade);
    }
    
    public Sentinela(String nome, int idade, int nivel, int experiencia,
            int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }
    
    @Override
    protected void aplicarBeneficioFirmware() {
        alterarLubrificacao(5);
    }
    
    @Override
    protected boolean aceitaInsumo(Insumo insumo) {
        return insumo == Insumo.OLEO_SINTETICO
                || insumo == Insumo.GRAXA_LITIO
                || insumo == Insumo.KIT_MANUTENCAO;
    }
    
    @Override
    public String getNomeModelo() {
        return "Sentinela";
    }
    
    @Override
    public String getCodigoCsvModelo() {
        return "SENTINELA";
    }
    
    @Override
    protected int getExpBaseTreino() {
        return 25;
    }

    @Override
    protected int getCustoBateriaTreino() {
        return 10;
    }

    @Override
    protected int getCustoLubrificacaoTreino() {
        return 10;
    }

    @Override
    protected int getExpBaseMapeamento() {
        return 15;
    }

    @Override
    protected int getCustoBateriaMapeamento() {
        return 5;
    }

    @Override
    protected int getCustoLubrificacaoMapeamento() {
        return 5;
    }

    @Override
    protected int getDeltaEstabilidadeMapeamento() {
        return 5;
    }

    @Override
    protected int getGanhoEstabilidadeDiagnostico() {
        return 15;
    }

    @Override
    protected int getCustoBateriaDiagnostico() {
        return 5;
    }

    @Override
    protected int getCustoLubrificacaoDiagnostico() {
        return 5;
    }

    @Override
    protected int getGanhoBateriaRecarga() {
        return 20;
    }

    @Override
    protected int getExpBaseCompeticao() {
        return 50;
    }

    @Override
    protected int getCustoBateriaCompeticao() {
        return 15;
    }

    @Override
    protected int getCustoLubrificacaoCompeticao() {
        return 15;
    }

    @Override
    protected int getDeltaEstabilidadeCompeticao() {
        return 5;
    }

    @Override
    protected int getDesgasteBateriaTurno() {
        return 2;
    }

    @Override
    protected int getDesgasteLubrificacaoTurno() {
        return 2;
    }

    @Override
    protected int getDesgasteEstabilidadeTurno() {
        return 2;
    }
}

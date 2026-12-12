/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.habilidade.AutoReparavel;

/**
 *
 * @author Davi Souza Mostaro
 */
public class Tita extends Androide implements AutoReparavel {
    public Tita(String nome, int idade){
        super(nome, idade);
    }
    
    public Tita(String nome, int idade, int nivel, int experiencia,
            int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }
    
    @Override
    public void executarAutoReparo() throws AndroideDesativadoException {
        validarAtivo();
        alterarLubrificacao(30);
        registrarAtividadeRealizada(false);
    }
    
    @Override
    protected void aplicarBeneficioFirmware() {
        alterarBateria(5);
    }
    
    @Override
    protected boolean aceitaInsumo(Insumo insumo) {
        return insumo == Insumo.GRAXA_LITIO
                || insumo == Insumo.GRAXA_ALTA_PRESSAO
                || insumo == Insumo.KIT_MANUTENCAO;
    }
    
    @Override
    public String getNomeModelo() {
        return "Titã";
    }
    
    @Override
    public String getCodigoCsvModelo() {
        return "TITA";
    }
    
    @Override
    protected int getExpBaseTreino() {
        return 40;
    }

    @Override
    protected int getCustoBateriaTreino() {
        return 15;
    }

    @Override
    protected int getCustoLubrificacaoTreino() {
        return 25;
    }

    @Override
    protected int getExpBaseMapeamento() {
        return 25;
    }

    @Override
    protected int getCustoBateriaMapeamento() {
        return 10;
    }

    @Override
    protected int getCustoLubrificacaoMapeamento() {
        return 15;
    }

    @Override
    protected int getDeltaEstabilidadeMapeamento() {
        return -5;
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
        return 10;
    }

    @Override
    protected int getGanhoBateriaRecarga() {
        return 20;
    }

    @Override
    protected int getExpBaseCompeticao() {
        return 65;
    }

    @Override
    protected int getCustoBateriaCompeticao() {
        return 20;
    }

    @Override
    protected int getCustoLubrificacaoCompeticao() {
        return 25;
    }

    @Override
    protected int getDeltaEstabilidadeCompeticao() {
        return -10;
    }

    @Override
    protected int getDesgasteBateriaTurno() {
        return 3;
    }

    @Override
    protected int getDesgasteLubrificacaoTurno() {
        return 6;
    }

    @Override
    protected int getDesgasteEstabilidadeTurno() {
        return 1;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.habilidade.Holografico;

/**
 *
 * @author Davi Souza Mostaro
 */
public class Holo extends Androide implements Holografico {
    public Holo(String nome, int idade){
        super(nome, idade);
    }
    
    public Holo(String nome, int idade, int nivel, int experiencia,
            int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }
    
    @Override
    public void projetarHolograma() throws AndroideDesativadoException {
        validarAtivo();
        alterarEstabilidade(10);
        registrarAtividadeRealizada(false);
    }
    
    @Override
    protected void aplicarBeneficioFirmware() {
        alterarEstabilidade(5);
    }
    
    @Override
    protected boolean aceitaInsumo(Insumo insumo) {
        return insumo == Insumo.LUBRIFICANTE_GRAFITE
                || insumo == Insumo.OLEO_SILICONE
                || insumo == Insumo.KIT_MANUTENCAO;
    }
    
    @Override
    public String getNomeModelo() {
        return "Holo";
    }
    
    @Override
    public String getCodigoCsvModelo() {
        return "HOLO";
    }
    
    @Override
    protected int getExpBaseTreino() {
        return 35;
    }

    @Override
    protected int getCustoBateriaTreino() {
        return 25;
    }

    @Override
    protected int getCustoLubrificacaoTreino() {
        return 10;
    }

    @Override
    protected int getExpBaseMapeamento() {
        return 20;
    }

    @Override
    protected int getCustoBateriaMapeamento() {
        return 20;
    }

    @Override
    protected int getCustoLubrificacaoMapeamento() {
        return 5;
    }

    @Override
    protected int getDeltaEstabilidadeMapeamento() {
        return 10;
    }

    @Override
    protected int getGanhoEstabilidadeDiagnostico() {
        return 35;
    }

    @Override
    protected int getCustoBateriaDiagnostico() {
        return 10;
    }

    @Override
    protected int getCustoLubrificacaoDiagnostico() {
        return 5;
    }

    @Override
    protected int getGanhoBateriaRecarga() {
        return 40;
    }

    @Override
    protected int getExpBaseCompeticao() {
        return 55;
    }

    @Override
    protected int getCustoBateriaCompeticao() {
        return 35;
    }

    @Override
    protected int getCustoLubrificacaoCompeticao() {
        return 15;
    }

    @Override
    protected int getDeltaEstabilidadeCompeticao() {
        return 15;
    }

    @Override
    protected int getDesgasteBateriaTurno() {
        return 8;
    }

    @Override
    protected int getDesgasteLubrificacaoTurno() {
        return 2;
    }

    @Override
    protected int getDesgasteEstabilidadeTurno() {
        return 3;
    }
}

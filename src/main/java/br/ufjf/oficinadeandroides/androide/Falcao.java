/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.habilidade.Voador;

/**
 *
 * @author Heitor Tetzner Pereira
 */
public class Falcao {

    public class Falcao extends Androide implements Voador {

        public Falcao(String nome, int idade) {
            super(nome, idade);
        }

        public Falcao(String nome, int idade, int nivel, int experiencia,
                int bateria, int lubrificacao, int estabilidade) {
            super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
        }

        @Override
        public void voar() throws AndroideDesativadoException {
            validarAtivo();
            alterarEstabilidade(10);
            registrarAtividadeRealizada(false);
        }

        @Override
        protected void aplicarBeneficioFirmware() {
            alterarBateria(5);
        }

        @Override
        protected boolean aceitaInsumo(Insumo insumo) {
            return insumo == Insumo.OLEO_SINTETICO
                    || insumo == Insumo.OLEO_AVIACAO
                    || insumo == Insumo.KIT_MANUTENCAO;
        }

        @Override
        public String getNomeModelo() {
            return "Falcão";
        }

        @Override
        public String getCodigoCsvModelo() {
            return "FALCAO";
        }

        @Override
        protected int getExpBaseTreino() {
            return 45;
        }

        @Override
        protected int getCustoBateriaTreino() {
            return 25;
        }

        @Override
        protected int getCustoLubrificacaoTreino() {
            return 15;
        }

        @Override
        protected int getExpBaseMapeamento() {
            return 25;
        }

        @Override
        protected int getCustoBateriaMapeamento() {
            return 15;
        }

        @Override
        protected int getCustoLubrificacaoMapeamento() {
            return 10;
        }

        @Override
        protected int getDeltaEstabilidadeMapeamento() {
            return 5;
        }

        @Override
        protected int getGanhoEstabilidadeDiagnostico() {
            return 20;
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
            return 30;
        }

        @Override
        protected int getExpBaseCompeticao() {
            return 70;
        }

        @Override
        protected int getCustoBateriaCompeticao() {
            return 30;
        }

        @Override
        protected int getCustoLubrificacaoCompeticao() {
            return 20;
        }

        @Override
        protected int getDeltaEstabilidadeCompeticao() {
            return 10;
        }

        @Override
        protected int getDesgasteBateriaTurno() {
            return 5;
        }

        @Override
        protected int getDesgasteLubrificacaoTurno() {
            return 4;
        }

        @Override
        protected int getDesgasteEstabilidadeTurno() {
            return 2;
        }
    }
}

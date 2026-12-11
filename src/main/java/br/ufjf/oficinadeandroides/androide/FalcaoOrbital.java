/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.excecao.RequisitoAtividadeException;
import br.ufjf.oficinadeandroides.habilidade.Autodidata;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Heitor Tetzner Pereira
 */
public class FalcaoOrbital extends Falcao implements Autodidata {

    private final Set<Integer> faixasReforcoUsadas;

    public FalcaoOrbital(String nome, int idade) {
        super(nome, idade);
        this.faixasReforcoUsadas = new HashSet<>();
    }

    public FalcaoOrbital(String nome, int idade, int nivel, int experiencia,
                         int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
        this.faixasReforcoUsadas = new HashSet<>();
    }

    @Override
    public void aprenderPorReforco() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        int faixaAtual = getNivel() / 10; // 0 para 0-9, 1 para 10-19, ..., 9 para 90-99

        if (faixasReforcoUsadas.contains(faixaAtual)) {
            int inicioFaixa = faixaAtual * 10;
            int fimFaixa = inicioFaixa + 9;
            throw new RequisitoAtividadeException(
                "O Falcão Orbital já utilizou aprenderPorReforco() na faixa de nível "
                + inicioFaixa + "-" + fimFaixa + "."
            );
        }

        faixasReforcoUsadas.add(faixaAtual);
        adicionarExperiencia(40);
        registrarAtividadeRealizada(false);
    }

    @Override
    protected boolean aceitaInsumo(Insumo insumo) {
        // Compatibilidade de insumos não é herdada: não aceita Óleo Sintético Leve
        return insumo == Insumo.OLEO_AVIACAO
            || insumo == Insumo.LUBRIFICANTE_GRAFITE
            || insumo == Insumo.KIT_MANUTENCAO;
    }

    @Override
    public String getNomeModelo() {
        return "Falcão Orbital";
    }

    @Override
    public String getCodigoCsvModelo() {
        return "FALCAO_ORBITAL";
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe base abstrata que representa um androide autônomo da oficina.
 * Centraliza atributos vitais, regras de progressão, cálculo de integridade
 * e validações gerais de atividades.
 * 
 * @author Heitor Tetzner Pereira
 */
public abstract class Androide {

    private final String nome;
    private final int idade;
    private int nivel;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;

    private boolean ultimaAtividadeRecarga;
    private final Set<Integer> competicoesDisputadas;

    /**
     * Construtor utilizado no cadastro via menu (valores iniciais padrão).
     */
    protected Androide(String nome, int idade) {
        this(nome, idade, 0, 0, 80, 80, 80);
    }

    /**
     * Construtor completo utilizado no carregamento/importação via CSV.
     */
    protected Androide(String nome, int idade, int nivel, int experiencia,
                       int bateria, int lubrificacao, int estabilidade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do androide não pode ser vazio.");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("A idade do androide não pode ser negativa.");
        }

        this.nome = nome.trim();
        this.idade = idade;
        this.nivel = limitar(nivel);
        this.experiencia = limitar(experiencia);
        this.bateria = limitar(bateria);
        this.lubrificacao = limitar(lubrificacao);
        this.estabilidade = limitar(estabilidade);
        this.ultimaAtividadeRecarga = false;
        this.competicoesDisputadas = new HashSet<>();
    }

    private int limitar(int valor) {
        if (valor < 0) return 0;
        if (valor > 99) return 99;
        return valor;
    }

    // --- Getters e Cálculos de Estado ---

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public int getNivel() {
        return nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public int getBateria() {
        return bateria;
    }

    public int getLubrificacao() {
        return lubrificacao;
    }

    public int getEstabilidade() {
        return estabilidade;
    }

    public int getIntegridade() {
        if (bateria == 0 || lubrificacao == 0 || estabilidade == 0) {
            return 0;
        }
        return (bateria + lubrificacao + estabilidade) / 3;
    }

    public boolean isAtivo() {
        return getIntegridade() > 0;
    }

    public int getModificadorNivel() {
        return nivel / 10;
    }

    public EstadoIntegridade getEstadoIntegridade() {
        int integridade = getIntegridade();
        if (integridade == 0) return EstadoIntegridade.DESATIVADO;
        if (integridade < 40) return EstadoIntegridade.CRITICO;
        if (integridade <= 70) return EstadoIntegridade.ATENCAO;
        return EstadoIntegridade.OPERACIONAL;
    }


}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.oficinadeandroides.androide;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.excecao.RequisitoAtividadeException;
import br.ufjf.oficinadeandroides.excecao.InsumoIncompativelException;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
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

    protected Androide(String nome, int idade) {
        this(nome, idade, 0, 0, 80, 80, 80);
    }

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
        if (valor < 0) {
            return 0;
        }
        if (valor > 99) {
            return 99;
        }
        return valor;
    }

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
        if (integridade == 0) {
            return EstadoIntegridade.DESATIVADO;
        }
        if (integridade < 40) {
            return EstadoIntegridade.CRITICO;
        }
        if (integridade <= 70) {
            return EstadoIntegridade.ATENCAO;
        }
        return EstadoIntegridade.OPERACIONAL;
    }

    public EstadoBateria getEstadoBateria() {
        return (bateria < 50) ? EstadoBateria.BATERIA_BAIXA : EstadoBateria.CARREGADO;
    }

    public EstadoLubrificacao getEstadoLubrificacao() {
        return (lubrificacao < 50) ? EstadoLubrificacao.RESSECADO : EstadoLubrificacao.LUBRIFICADO;
    }

    public EstadoEstabilidade getEstadoEstabilidade() {
        return (estabilidade < 50) ? EstadoEstabilidade.INSTAVEL : EstadoEstabilidade.ESTAVEL;
    }

    protected void alterarBateria(int delta) {
        this.bateria = limitar(this.bateria + delta);
    }

    protected void alterarLubrificacao(int delta) {
        this.lubrificacao = limitar(this.lubrificacao + delta);
    }

    protected void alterarEstabilidade(int delta) {
        this.estabilidade = limitar(this.estabilidade + delta);
    }

    protected void adicionarExperiencia(int ganho) {
        if (ganho <= 0) {
            return;
        }

        if (this.nivel == 99) {
            this.experiencia = Math.min(99, this.experiencia + ganho);
            return;
        }

        int totalExp = this.experiencia + ganho;
        while (totalExp >= 100 && this.nivel < 99) {
            totalExp -= 100;
            this.nivel++;
            aplicarBeneficioFirmware();
        }

        if (this.nivel == 99) {
            this.experiencia = Math.min(99, totalExp);
        } else {
            this.experiencia = totalExp;
        }
    }

    protected void validarAtivo() throws AndroideDesativadoException {
        if (!isAtivo()) {
            throw new AndroideDesativadoException(
                    "O androide " + nome + " está desativado (Integridade = 0) e não pode realizar atividades."
            );
        }
    }

    protected void registrarAtividadeRealizada(boolean foiRecarga) {
        this.ultimaAtividadeRecarga = foiRecarga;
    }

    public String exibirInformacoes() {
        return String.format(
                "Modelo: %s | Nome: %s | Idade: %d | Nível: %d | Exp: %d | Bateria: %d | Lubrificação: %d | Estabilidade: %d | Integridade: %d",
                getNomeModelo(), nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade, getIntegridade()
        );
    }

    public String exibirEstadoAtual() {
        return String.format(
            "[%s - %s] Integridade: %s | Bateria: %s | Lubrificação: %s | Estabilidade: %s",
            getNomeModelo(), nome,
            getEstadoIntegridade().formatarComValor(getIntegridade()),
            getEstadoBateria().formatarComValor(bateria),
            getEstadoLubrificacao().formatarComValor(lubrificacao),
            getEstadoEstabilidade().formatarComValor(estabilidade)
        );
    }

    public void treinarNoCircuito() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        if (getIntegridade() <= 40 || bateria < 20 || lubrificacao < 20) {
            throw new RequisitoAtividadeException(
                    "Requisitos não atendidos para Treinar no Circuito (Integridade > 40, Bateria >= 20, Lubrificação >= 20)."
            );
        }

        int mod = getModificadorNivel();
        int ganhoExp = Math.max(0, getExpBaseTreino() - mod);
        int custoBat = getCustoBateriaTreino() + mod;
        int custoLub = getCustoLubrificacaoTreino() + mod;

        alterarBateria(-custoBat);
        alterarLubrificacao(-custoLub);
        adicionarExperiencia(ganhoExp);
        registrarAtividadeRealizada(false);
    }

    public void mapearSetor() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        if (getIntegridade() <= 20 || bateria < 15 || lubrificacao < 15) {
            throw new RequisitoAtividadeException(
                    "Requisitos não atendidos para Mapear Setor (Integridade > 20, Bateria >= 15, Lubrificação >= 15)."
            );
        }

        int mod = getModificadorNivel();
        int ganhoExp = Math.max(0, getExpBaseMapeamento() - mod);
        int custoBat = getCustoBateriaMapeamento() + mod;
        int custoLub = getCustoLubrificacaoMapeamento() + mod;
        int deltaEst = getDeltaEstabilidadeMapeamento();

        alterarBateria(-custoBat);
        alterarLubrificacao(-custoLub);
        if (deltaEst < 0) {
            alterarEstabilidade(deltaEst - mod);
        } else {
            alterarEstabilidade(deltaEst);
        }
        adicionarExperiencia(ganhoExp);
        registrarAtividadeRealizada(false);
    }

    public void executarDiagnostico() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        if (getIntegridade() <= 20 || bateria < 50 || lubrificacao < 50) {
            throw new RequisitoAtividadeException(
                    "Requisitos não atendidos para Executar Diagnóstico (Integridade > 20, Bateria >= 50, Lubrificação >= 50)."
            );
        }

        int mod = getModificadorNivel();
        int ganhoEst = getGanhoEstabilidadeDiagnostico();
        int custoBat = getCustoBateriaDiagnostico() + mod;
        int custoLub = getCustoLubrificacaoDiagnostico() + mod;

        alterarBateria(-custoBat);
        alterarLubrificacao(-custoLub);
        alterarEstabilidade(ganhoEst);
        registrarAtividadeRealizada(false);
    }

    public void lubrificar(Insumo insumo)
            throws AndroideDesativadoException, RequisitoAtividadeException, InsumoIncompativelException {
        validarAtivo();
        if (lubrificacao >= 90) {
            throw new RequisitoAtividadeException(
                    "O androide já está com lubrificação >= 90 e não pode ser lubrificado."
            );
        }
        if (insumo == null || !aceitaInsumo(insumo)) {
            throw new InsumoIncompativelException(
                    "O insumo " + insumo + " não é compatível com o modelo " + getNomeModelo() + "."
            );
        }

        alterarLubrificacao(insumo.getBonusLubrificacao());
        registrarAtividadeRealizada(false);
    }

    public void recarregar() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        if (bateria >= 90) {
            throw new RequisitoAtividadeException(
                    "O androide já está com bateria >= 90 e não pode recarregar."
            );
        }
        if (ultimaAtividadeRecarga) {
            throw new RequisitoAtividadeException(
                    "O androide não pode recarregar duas vezes seguidas. Realize outra atividade antes."
            );
        }

        alterarBateria(getGanhoBateriaRecarga());
        registrarAtividadeRealizada(true);
    }

    public void disputarCompeticao() throws AndroideDesativadoException, RequisitoAtividadeException {
        validarAtivo();
        if (getIntegridade() <= 40 || bateria < 50 || lubrificacao < 50) {
            throw new RequisitoAtividadeException(
                    "Requisitos vitais não atendidos para Competição (Integridade > 40, Bateria >= 50, Lubrificação >= 50)."
            );
        }
        if (nivel == 0 || nivel % 15 != 0) {
            throw new RequisitoAtividadeException(
                    "Apenas androides em níveis múltiplos de 15 maiores que zero (15, 30, 45...) podem competir."
            );
        }
        if (competicoesDisputadas.contains(nivel)) {
            throw new RequisitoAtividadeException(
                    "Este androide já disputou a competição da categoria de nível " + nivel + "."
            );
        }

        int mod = getModificadorNivel();
        int nivelAtual = this.nivel;

        int ganhoExp = Math.max(0, getExpBaseCompeticao() - mod);
        int custoBat = getCustoBateriaCompeticao() + mod;
        int custoLub = getCustoLubrificacaoCompeticao() + mod;
        int deltaEst = getDeltaEstabilidadeCompeticao();

        alterarBateria(-custoBat);
        alterarLubrificacao(-custoLub);
        if (deltaEst < 0) {
            alterarEstabilidade(deltaEst - mod);
        } else {
            alterarEstabilidade(deltaEst);
        }

        competicoesDisputadas.add(nivelAtual);
        adicionarExperiencia(ganhoExp);
        registrarAtividadeRealizada(false);
    }

    public void sofrerDesgasteTurno() {
        if (!isAtivo()) {
            return;
        }
        alterarBateria(-getDesgasteBateriaTurno());
        alterarLubrificacao(-getDesgasteLubrificacaoTurno());
        alterarEstabilidade(-getDesgasteEstabilidadeTurno());
    }

    public abstract String getNomeModelo();

    public abstract String getCodigoCsvModelo();

    protected abstract void aplicarBeneficioFirmware();

    protected abstract boolean aceitaInsumo(Insumo insumo);

    protected abstract int getExpBaseTreino();

    protected abstract int getCustoBateriaTreino();

    protected abstract int getCustoLubrificacaoTreino();

    protected abstract int getExpBaseMapeamento();

    protected abstract int getCustoBateriaMapeamento();

    protected abstract int getCustoLubrificacaoMapeamento();

    protected abstract int getDeltaEstabilidadeMapeamento();

    protected abstract int getGanhoEstabilidadeDiagnostico();

    protected abstract int getCustoBateriaDiagnostico();

    protected abstract int getCustoLubrificacaoDiagnostico();

    protected abstract int getGanhoBateriaRecarga();

    protected abstract int getExpBaseCompeticao();

    protected abstract int getCustoBateriaCompeticao();

    protected abstract int getCustoLubrificacaoCompeticao();

    protected abstract int getDeltaEstabilidadeCompeticao();

    protected abstract int getDesgasteBateriaTurno();

    protected abstract int getDesgasteLubrificacaoTurno();

    protected abstract int getDesgasteEstabilidadeTurno();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Androide androide = (Androide) o;
        return idade == androide.idade
                && nivel == androide.nivel
                && experiencia == androide.experiencia
                && bateria == androide.bateria
                && lubrificacao == androide.lubrificacao
                && estabilidade == androide.estabilidade
                && Objects.equals(nome, androide.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

}

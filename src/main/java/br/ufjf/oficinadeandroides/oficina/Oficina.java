package br.ufjf.oficinadeandroides.oficina;

import br.ufjf.oficinadeandroides.almoxarifado.Almoxarifado;
import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.androide.Androide;
import br.ufjf.oficinadeandroides.androide.Falcao;
import br.ufjf.oficinadeandroides.androide.FalcaoOrbital;
import br.ufjf.oficinadeandroides.androide.Holo;
import br.ufjf.oficinadeandroides.androide.Nautilus;
import br.ufjf.oficinadeandroides.androide.Sentinela;
import br.ufjf.oficinadeandroides.androide.Tita;
import br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException;
import br.ufjf.oficinadeandroides.excecao.EstoqueInsuficienteException;
import br.ufjf.oficinadeandroides.excecao.InsumoIncompativelException;
import br.ufjf.oficinadeandroides.excecao.RequisitoAtividadeException;
import br.ufjf.oficinadeandroides.habilidade.AutoReparavel;
import br.ufjf.oficinadeandroides.habilidade.Autodidata;
import br.ufjf.oficinadeandroides.habilidade.Holografico;
import br.ufjf.oficinadeandroides.habilidade.Submersivel;
import br.ufjf.oficinadeandroides.habilidade.Voador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Centraliza a gestão da oficina: guarda os androides (sem duplicatas),
 * executa as atividades, desconta insumos do almoxarifado e faz o tempo passar.
 *
 * <p>Cada atividade realizada com sucesso conta uma unidade de tempo. Se a
 * atividade for recusada (exceção), o tempo não passa.</p>
 *
 * @author Caio Bertelli
 */
public class Oficina {

    /** Códigos dos modelos, iguais aos usados na coluna "modelo" do CSV. */
    public static final String[] MODELOS = {"FALCAO", "FALCAO_ORBITAL", "HOLO", "SENTINELA", "NAUTILUS", "TITA"};

    public static final String VOAR = "Voar";
    public static final String PROJETAR_HOLOGRAMA = "Projetar holograma";
    public static final String SUBMERGIR = "Submergir";
    public static final String AUTO_REPARO = "Executar auto-reparo";
    public static final String APRENDER_POR_REFORCO = "Aprender por reforço";

    // ArrayList (e não HashSet) porque equals/hashCode do androide usam atributos
    // que mudam durante as atividades: num HashSet o objeto ficaria "perdido".
    private final List<Androide> androides;
    private final Almoxarifado almoxarifado;
    private final RelogioOficina relogio;
    private int totalCriados;

    public Oficina() {
        this.androides = new ArrayList<>();
        this.almoxarifado = new Almoxarifado();
        this.relogio = new RelogioOficina();
        this.totalCriados = 0;
    }

    /**
     * Cria um androide do modelo indicado pelo código do CSV (ex.: "FALCAO").
     *
     * @throws IllegalArgumentException se o modelo não existir
     */
    public static Androide criarAndroide(String modelo, String nome, int idade, int nivel, int experiencia,
            int bateria, int lubrificacao, int estabilidade) {
        switch (modelo) {
            case "FALCAO":
                return new Falcao(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "FALCAO_ORBITAL":
                return new FalcaoOrbital(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "HOLO":
                return new Holo(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "SENTINELA":
                return new Sentinela(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "NAUTILUS":
                return new Nautilus(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "TITA":
                return new Tita(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            default:
                throw new IllegalArgumentException("modelo desconhecido: " + modelo);
        }
    }

    // ---------------------------------------------------------------- cadastro

    /**
     * Adiciona o androide se não houver outro igual (mesmos atributos).
     *
     * @return true se foi adicionado, false se era duplicado
     */
    public boolean adicionarAndroide(Androide androide) {
        if (androides.contains(androide)) {
            return false;
        }
        androides.add(androide);
        totalCriados++;
        return true;
    }

    public void removerAndroide(Androide androide) {
        androides.remove(androide);
    }

    /** Lista somente para leitura: só a Oficina altera a lista. */
    public List<Androide> getAndroides() {
        return Collections.unmodifiableList(androides);
    }

    public int getTotalCriados() {
        return totalCriados;
    }

    public Almoxarifado getAlmoxarifado() {
        return almoxarifado;
    }

    public RelogioOficina getRelogio() {
        return relogio;
    }

    // -------------------------------------------------------------- atividades
    // Cada método devolve true se a atividade encerrou um turno (houve desgaste).

    public boolean treinar(Androide androide) throws AndroideDesativadoException, RequisitoAtividadeException {
        androide.treinarNoCircuito();
        return passarTempo();
    }

    public boolean mapearSetor(Androide androide) throws AndroideDesativadoException, RequisitoAtividadeException {
        androide.mapearSetor();
        return passarTempo();
    }

    public boolean executarDiagnostico(Androide androide)
            throws AndroideDesativadoException, RequisitoAtividadeException {
        androide.executarDiagnostico();
        return passarTempo();
    }

    public boolean lubrificar(Androide androide, Insumo insumo) throws AndroideDesativadoException,
            RequisitoAtividadeException, InsumoIncompativelException, EstoqueInsuficienteException {
        // Confere o estoque antes, para não lubrificar sem ter o insumo.
        if (almoxarifado.getQuantidade(insumo) <= 0) {
            throw new EstoqueInsuficienteException("Não há unidades de " + insumo + " no almoxarifado.");
        }
        androide.lubrificar(insumo);
        almoxarifado.retirar(insumo);
        return passarTempo();
    }

    public boolean recarregar(Androide androide) throws AndroideDesativadoException, RequisitoAtividadeException {
        androide.recarregar();
        return passarTempo();
    }

    public boolean disputarCompeticao(Androide androide)
            throws AndroideDesativadoException, RequisitoAtividadeException {
        androide.disputarCompeticao();
        return passarTempo();
    }

    /** Nomes das habilidades especiais que o androide possui (pode ser vazia). */
    public List<String> getHabilidades(Androide androide) {
        List<String> habilidades = new ArrayList<>();
        if (androide instanceof Voador) {
            habilidades.add(VOAR);
        }
        if (androide instanceof Holografico) {
            habilidades.add(PROJETAR_HOLOGRAMA);
        }
        if (androide instanceof Submersivel) {
            habilidades.add(SUBMERGIR);
        }
        if (androide instanceof AutoReparavel) {
            habilidades.add(AUTO_REPARO);
        }
        if (androide instanceof Autodidata) {
            habilidades.add(APRENDER_POR_REFORCO);
        }
        return habilidades;
    }

    public boolean usarHabilidade(Androide androide, String habilidade)
            throws AndroideDesativadoException, RequisitoAtividadeException {
        if (!getHabilidades(androide).contains(habilidade)) {
            throw new RequisitoAtividadeException(androide.getNome() + " não possui a habilidade " + habilidade + ".");
        }
        switch (habilidade) {
            case VOAR:
                ((Voador) androide).voar();
                break;
            case PROJETAR_HOLOGRAMA:
                ((Holografico) androide).projetarHolograma();
                break;
            case SUBMERGIR:
                ((Submersivel) androide).submergir();
                break;
            case AUTO_REPARO:
                ((AutoReparavel) androide).executarAutoReparo();
                break;
            default:
                ((Autodidata) androide).aprenderPorReforco();
                break;
        }
        return passarTempo();
    }

    /** Conta uma unidade de tempo e, se o turno acabou, aplica o desgaste em todos os ativos. */
    private boolean passarTempo() {
        boolean fimDoTurno = relogio.avancarUnidadeTempo();
        if (fimDoTurno) {
            for (Androide androide : androides) {
                androide.sofrerDesgasteTurno(); // o próprio androide ignora se estiver desativado
            }
        }
        return fimDoTurno;
    }

    public void reporAlmoxarifado() {
        almoxarifado.repor();
    }
}

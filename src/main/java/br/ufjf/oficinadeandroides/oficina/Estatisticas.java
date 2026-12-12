package br.ufjf.oficinadeandroides.oficina;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.androide.Androide;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Calcula as informações globais da oficina.
 *
 * <p>Os valores são sempre calculados na hora, a partir do estado atual da
 * {@link Oficina}, por isso nunca ficam desatualizados. O mesmo mapa de
 * indicadores é usado para exibir na tela e para exportar em CSV.</p>
 *
 * @author Caio Bertelli
 */
public class Estatisticas {

    private final Oficina oficina;

    public Estatisticas(Oficina oficina) {
        this.oficina = oficina;
    }

    public int contarPorModelo(String modelo) {
        int quantidade = 0;
        for (Androide androide : oficina.getAndroides()) {
            if (androide.getCodigoCsvModelo().equals(modelo)) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public int contarAtivos() {
        int ativos = 0;
        for (Androide androide : oficina.getAndroides()) {
            if (androide.isAtivo()) {
                ativos++;
            }
        }
        return ativos;
    }

    public int contarDesativados() {
        return oficina.getAndroides().size() - contarAtivos();
    }

    /** @return o androide de maior nível, ou null se a oficina estiver vazia */
    public Androide getMaiorNivel() {
        Androide maior = null;
        for (Androide androide : oficina.getAndroides()) {
            if (maior == null || androide.getNivel() > maior.getNivel()) {
                maior = androide;
            }
        }
        return maior;
    }

    /** @return o androide de menor nível, ou null se a oficina estiver vazia */
    public Androide getMenorNivel() {
        Androide menor = null;
        for (Androide androide : oficina.getAndroides()) {
            if (menor == null || androide.getNivel() < menor.getNivel()) {
                menor = androide;
            }
        }
        return menor;
    }

    /** Todos os indicadores, na ordem em que devem ser exibidos (nome do indicador -> valor). */
    public Map<String, String> getIndicadores() {
        Map<String, String> indicadores = new LinkedHashMap<>();

        indicadores.put("Total de androides criados", String.valueOf(oficina.getTotalCriados()));
        indicadores.put("Androides na oficina", String.valueOf(oficina.getAndroides().size()));
        for (String modelo : Oficina.MODELOS) {
            indicadores.put("Androides " + modelo, String.valueOf(contarPorModelo(modelo)));
        }
        indicadores.put("Maior nivel", descrever(getMaiorNivel()));
        indicadores.put("Menor nivel", descrever(getMenorNivel()));
        indicadores.put("Androides ativos", String.valueOf(contarAtivos()));
        indicadores.put("Androides desativados", String.valueOf(contarDesativados()));
        indicadores.put("Turno atual", String.valueOf(oficina.getRelogio().getTurnoAtual()));
        indicadores.put("Unidades de tempo usadas no turno", oficina.getRelogio().getUnidadesNoTurno()
                + " de " + RelogioOficina.UNIDADES_POR_TURNO);
        for (Insumo insumo : Insumo.values()) {
            indicadores.put("Estoque " + insumo, String.valueOf(oficina.getAlmoxarifado().getQuantidade(insumo)));
        }
        return indicadores;
    }

    /** Texto curto do androide para os indicadores de maior e menor nível. */
    private String descrever(Androide androide) {
        if (androide == null) {
            return "nenhum androide";
        }
        return androide.getNome() + " (" + androide.getNomeModelo() + ", nivel " + androide.getNivel() + ")";
    }
}

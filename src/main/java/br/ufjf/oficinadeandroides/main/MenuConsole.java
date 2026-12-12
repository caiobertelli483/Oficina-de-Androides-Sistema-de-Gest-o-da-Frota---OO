package br.ufjf.oficinadeandroides.main;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.androide.Androide;
import br.ufjf.oficinadeandroides.arquivo.EscritorCSV;
import br.ufjf.oficinadeandroides.arquivo.LeitorCSV;
import br.ufjf.oficinadeandroides.excecao.OficinaException;
import br.ufjf.oficinadeandroides.oficina.Estatisticas;
import br.ufjf.oficinadeandroides.oficina.Oficina;
import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Menu de console: lê o que o usuário digita e chama a {@link Oficina}.
 *
 * <p>Toda entrada inválida é tratada aqui, com mensagem e nova tentativa,
 * para que o programa nunca seja encerrado por erro do usuário.</p>
 *
 * @author Caio Bertelli
 */
public class MenuConsole {

    private static final Path ARQUIVO_ANDROIDES = Paths.get("dados", "androides.csv");
    private static final Path ARQUIVO_ESTOQUE = Paths.get("dados", "estoque.csv");

    private final Oficina oficina;
    private final Estatisticas estatisticas;
    private final Scanner scanner;

    public MenuConsole(Oficina oficina) {
        this.oficina = oficina;
        this.estatisticas = new Estatisticas(oficina);
        this.scanner = new Scanner(System.in);
    }

    /** Carrega dados/androides.csv e dados/estoque.csv. Se algo falhar, avisa e continua. */
    public void carregarDadosIniciais() {
        List<String> avisos = new ArrayList<>();
        try {
            adicionarAndroides(LeitorCSV.lerAndroides(ARQUIVO_ANDROIDES, avisos));
        } catch (OficinaException e) {
            System.out.println("Aviso: " + e.getMessage() + " A oficina começa sem androides.");
        }
        try {
            Map<Insumo, Integer> estoque = LeitorCSV.lerEstoque(ARQUIVO_ESTOQUE, avisos);
            for (Map.Entry<Insumo, Integer> item : estoque.entrySet()) {
                oficina.getAlmoxarifado().definirQuantidade(item.getKey(), item.getValue());
            }
        } catch (OficinaException e) {
            System.out.println("Aviso: " + e.getMessage() + " O almoxarifado começa vazio.");
        }
        mostrarAvisos(avisos);
    }

    /** Laço principal: mostra o menu e executa a opção até o usuário escolher Encerrar. */
    public void executar() {
        System.out.println("=== Oficina de Androides ===");
        int opcao;
        do {
            mostrarMenu();
            opcao = lerOpcao("Escolha uma opção: ", 1, 18);
            System.out.println();
            switch (opcao) {
                case 1: cadastrar(); break;
                case 2: listar(); break;
                case 3: remover(); break;
                case 4: exibirInformacoes(); break;
                case 5: exibirEstadoAtual(); break;
                case 6: case 7: case 8: case 9: case 10: case 11: case 12:
                    realizarAtividade(opcao);
                    break;
                case 13: reporAlmoxarifado(); break;
                case 14: exibirEstatisticas(); break;
                case 15: exportarEstatisticas(); break;
                case 16: importarAndroides(); break;
                case 17: exportarAndroides(); break;
                default: System.out.println("Encerrando o sistema. Até logo!"); break;
            }
        } while (opcao != 18);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("Turno " + oficina.getRelogio().getTurnoAtual()
                + " | unidades de tempo no turno: " + oficina.getRelogio().getUnidadesNoTurno());
        System.out.println(" 1 - Cadastrar androide          10 - Recarregar");
        System.out.println(" 2 - Listar androides            11 - Disputar competição de robótica");
        System.out.println(" 3 - Remover androide            12 - Usar habilidade especial");
        System.out.println(" 4 - Exibir informações          13 - Repor almoxarifado");
        System.out.println(" 5 - Exibir estado atual         14 - Exibir estatísticas");
        System.out.println(" 6 - Treinar no circuito         15 - Exportar estatísticas (CSV)");
        System.out.println(" 7 - Mapear setor                16 - Importar androides (CSV)");
        System.out.println(" 8 - Executar diagnóstico        17 - Exportar androides (CSV)");
        System.out.println(" 9 - Lubrificar                  18 - Encerrar sistema");
    }

    // ------------------------------------------------------------------ ações

    private void cadastrar() {
        System.out.println("Modelos:");
        for (int i = 0; i < Oficina.MODELOS.length; i++) {
            System.out.println(" " + (i + 1) + " - " + Oficina.MODELOS[i]);
        }
        String modelo = Oficina.MODELOS[lerOpcao("Modelo: ", 1, Oficina.MODELOS.length) - 1];
        String nome = lerNome();
        int idade = lerOpcao("Idade: ", 0, Integer.MAX_VALUE);

        // Cadastro pelo menu: nível 0, experiência 0 e Bateria/Lubrificação/Estabilidade 80.
        Androide novo = Oficina.criarAndroide(modelo, nome, idade, 0, 0, 80, 80, 80);
        if (oficina.adicionarAndroide(novo)) {
            System.out.println("Androide cadastrado: " + novo.exibirInformacoes());
        } else {
            System.out.println("Já existe um androide com exatamente esses dados. Cadastro ignorado.");
        }
    }

    private void listar() {
        List<Androide> androides = oficina.getAndroides();
        if (androides.isEmpty()) {
            System.out.println("Nenhum androide cadastrado.");
            return;
        }
        for (int i = 0; i < androides.size(); i++) {
            Androide a = androides.get(i);
            System.out.println(" " + (i + 1) + " - " + a.getNome() + " (" + a.getNomeModelo() + ", nível "
                    + a.getNivel() + ", " + a.getEstadoIntegridade() + ")");
        }
    }

    private void remover() {
        Androide androide = escolherAndroide();
        if (androide != null) {
            oficina.removerAndroide(androide);
            System.out.println(androide.getNome() + " foi removido da oficina.");
        }
    }

    private void exibirInformacoes() {
        Androide androide = escolherAndroide();
        if (androide != null) {
            System.out.println(androide.exibirInformacoes());
        }
    }

    private void exibirEstadoAtual() {
        Androide androide = escolherAndroide();
        if (androide != null) {
            System.out.println(androide.exibirEstadoAtual());
        }
    }

    /** Opções 6 a 12: todas seguem o mesmo fluxo, só muda a atividade chamada. */
    private void realizarAtividade(int opcao) {
        Androide androide = escolherAndroide();
        if (androide == null) {
            return;
        }
        try {
            boolean fimDoTurno;
            switch (opcao) {
                case 6: fimDoTurno = oficina.treinar(androide); break;
                case 7: fimDoTurno = oficina.mapearSetor(androide); break;
                case 8: fimDoTurno = oficina.executarDiagnostico(androide); break;
                case 9: fimDoTurno = oficina.lubrificar(androide, escolherInsumo()); break;
                case 10: fimDoTurno = oficina.recarregar(androide); break;
                case 11: fimDoTurno = oficina.disputarCompeticao(androide); break;
                default:
                    String habilidade = escolherHabilidade(androide);
                    if (habilidade == null) {
                        return;
                    }
                    fimDoTurno = oficina.usarHabilidade(androide, habilidade);
                    break;
            }
            System.out.println("Atividade realizada!");
            System.out.println(androide.exibirInformacoes());
            if (fimDoTurno) {
                System.out.println("Fim do turno: todos os androides ativos sofreram desgaste natural.");
            }
        } catch (OficinaException e) {
            // Um único catch serve para todas as exceções da oficina (todas herdam de OficinaException).
            System.out.println("Atividade não realizada: " + e.getMessage());
        }
    }

    private void reporAlmoxarifado() {
        oficina.reporAlmoxarifado();
        System.out.println("Almoxarifado reposto (insumos com menos de 3 unidades receberam +5).");
        for (Insumo insumo : Insumo.values()) {
            System.out.println(" " + insumo + ": " + oficina.getAlmoxarifado().getQuantidade(insumo));
        }
    }

    private void exibirEstatisticas() {
        for (Map.Entry<String, String> indicador : estatisticas.getIndicadores().entrySet()) {
            System.out.println(" " + indicador.getKey() + ": " + indicador.getValue());
        }
    }

    private void exportarEstatisticas() {
        try {
            Path arquivo = EscritorCSV.exportarEstatisticas(estatisticas.getIndicadores());
            System.out.println("Estatísticas exportadas para " + arquivo);
        } catch (IOException e) {
            System.out.println("Não foi possível exportar: " + e.getMessage());
        }
    }

    private void importarAndroides() {
        System.out.print("Caminho do arquivo CSV: ");
        String texto = scanner.nextLine().trim();
        List<String> avisos = new ArrayList<>();
        try {
            adicionarAndroides(LeitorCSV.lerAndroides(Paths.get(texto), avisos));
        } catch (OficinaException e) {
            System.out.println("Importação cancelada: " + e.getMessage());
        } catch (InvalidPathException e) {
            System.out.println("Importação cancelada: caminho inválido.");
        }
        mostrarAvisos(avisos);
    }

    private void exportarAndroides() {
        try {
            Path arquivo = EscritorCSV.exportarAndroides(oficina.getAndroides());
            System.out.println("Androides exportados para " + arquivo);
        } catch (IOException e) {
            System.out.println("Não foi possível exportar: " + e.getMessage());
        }
    }

    // --------------------------------------------------------------- auxiliares

    /** Adiciona os androides lidos de um arquivo, informando os duplicados. */
    private void adicionarAndroides(List<Androide> lidos) {
        int adicionados = 0;
        for (Androide androide : lidos) {
            if (oficina.adicionarAndroide(androide)) {
                adicionados++;
            } else {
                System.out.println("Duplicado ignorado: " + androide.getNome() + " (" + androide.getNomeModelo() + ")");
            }
        }
        System.out.println(adicionados + " androide(s) adicionado(s).");
    }

    private void mostrarAvisos(List<String> avisos) {
        for (String aviso : avisos) {
            System.out.println("Aviso: " + aviso);
        }
    }

    /** Mostra a lista e devolve o androide escolhido, ou null se não houver nenhum ou o usuário cancelar. */
    private Androide escolherAndroide() {
        List<Androide> androides = oficina.getAndroides();
        if (androides.isEmpty()) {
            System.out.println("Nenhum androide cadastrado.");
            return null;
        }
        listar();
        int numero = lerOpcao("Número do androide (0 para cancelar): ", 0, androides.size());
        if (numero == 0) {
            return null;
        }
        return androides.get(numero - 1);
    }

    private Insumo escolherInsumo() {
        Insumo[] insumos = Insumo.values();
        for (int i = 0; i < insumos.length; i++) {
            System.out.println(" " + (i + 1) + " - " + insumos[i] + " (+" + insumos[i].getBonusLubrificacao()
                    + ", estoque: " + oficina.getAlmoxarifado().getQuantidade(insumos[i]) + ")");
        }
        return insumos[lerOpcao("Insumo: ", 1, insumos.length) - 1];
    }

    /** @return a habilidade escolhida, ou null se o androide não tiver nenhuma */
    private String escolherHabilidade(Androide androide) {
        List<String> habilidades = oficina.getHabilidades(androide);
        if (habilidades.isEmpty()) {
            System.out.println(androide.getNome() + " (" + androide.getNomeModelo()
                    + ") não possui habilidades especiais.");
            return null;
        }
        for (int i = 0; i < habilidades.size(); i++) {
            System.out.println(" " + (i + 1) + " - " + habilidades.get(i));
        }
        return habilidades.get(lerOpcao("Habilidade: ", 1, habilidades.size()) - 1);
    }

    /** Lê um número inteiro entre minimo e maximo, repetindo a pergunta até ser válido. */
    private int lerOpcao(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // texto não é número: cai na mensagem abaixo e pergunta de novo
            }
            if (maximo == Integer.MAX_VALUE) {
                System.out.println("Valor inválido. Digite um número inteiro a partir de " + minimo + ".");
            } else {
                System.out.println("Valor inválido. Digite um número inteiro entre " + minimo + " e " + maximo + ".");
            }
        }
    }

    /** O nome não pode ser vazio nem ter ";", que quebraria o CSV na exportação. */
    private String lerNome() {
        while (true) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            if (!nome.isEmpty() && !nome.contains(";")) {
                return nome;
            }
            System.out.println("Nome inválido: não pode ser vazio nem conter \";\".");
        }
    }
}

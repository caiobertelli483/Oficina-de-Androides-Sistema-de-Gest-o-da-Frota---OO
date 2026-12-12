package br.ufjf.oficinadeandroides.arquivo;

import br.ufjf.oficinadeandroides.almoxarifado.Insumo;
import br.ufjf.oficinadeandroides.androide.Androide;
import br.ufjf.oficinadeandroides.excecao.ArquivoInvalidoException;
import br.ufjf.oficinadeandroides.oficina.Oficina;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Lê os arquivos CSV da oficina (separador ";", UTF-8, primeira linha é o cabeçalho).
 *
 * <p>Linhas inválidas não interrompem a leitura: são ignoradas e o motivo é
 * guardado na lista de avisos recebida, para o menu mostrar ao usuário.</p>
 *
 * @author Caio Bertelli
 */
public class LeitorCSV {

    private static final String SEPARADOR = ";";

    /**
     * Parte genérica: lê o arquivo e devolve as linhas de dados já separadas em colunas,
     * pulando o cabeçalho e as linhas em branco. Linhas com quantidade errada de colunas
     * entram nos avisos e ficam de fora. O índice 0 de cada vetor guarda o número da linha.
     */
    private static List<String[]> lerLinhas(Path caminho, int colunas, List<String> avisos)
            throws ArquivoInvalidoException {
        List<String> linhas;
        try {
            linhas = Files.readAllLines(caminho, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ArquivoInvalidoException("Não foi possível ler o arquivo " + caminho + ".");
        }
        if (linhas.isEmpty()) {
            throw new ArquivoInvalidoException("O arquivo " + caminho + " está vazio (falta o cabeçalho).");
        }

        List<String[]> dados = new ArrayList<>();
        for (int i = 1; i < linhas.size(); i++) { // i = 0 é o cabeçalho
            String linha = linhas.get(i);
            int numeroLinha = i + 1;
            if (linha.trim().isEmpty()) {
                continue;
            }
            String[] partes = linha.split(SEPARADOR, -1); // -1 mantém colunas vazias no final
            if (partes.length != colunas) {
                avisos.add(aviso(caminho, numeroLinha,
                        "esperava " + colunas + " colunas e encontrou " + partes.length));
                continue;
            }
            String[] registro = new String[colunas + 1];
            registro[0] = String.valueOf(numeroLinha);
            for (int c = 0; c < colunas; c++) {
                registro[c + 1] = partes[c].trim();
            }
            dados.add(registro);
        }
        return dados;
    }

    /** Lê um arquivo no formato modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade. */
    public static List<Androide> lerAndroides(Path caminho, List<String> avisos) throws ArquivoInvalidoException {
        List<Androide> androides = new ArrayList<>();
        for (String[] r : lerLinhas(caminho, 8, avisos)) {
            try {
                String modelo = r[1];
                if (!modeloValido(modelo)) {
                    throw new IllegalArgumentException("modelo desconhecido \"" + modelo + "\"");
                }
                String nome = r[2];
                int idade = lerNumero(r[3], "idade", 0, Integer.MAX_VALUE);
                int nivel = lerNumero(r[4], "nivel", 0, 99);
                int experiencia = lerNumero(r[5], "experiencia", 0, 99);
                int bateria = lerNumero(r[6], "bateria", 0, 99);
                int lubrificacao = lerNumero(r[7], "lubrificacao", 0, 99);
                int estabilidade = lerNumero(r[8], "estabilidade", 0, 99);
                androides.add(Oficina.criarAndroide(modelo, nome, idade, nivel, experiencia,
                        bateria, lubrificacao, estabilidade));
            } catch (IllegalArgumentException e) {
                avisos.add(aviso(caminho, Integer.parseInt(r[0]), e.getMessage()));
            }
        }
        return androides;
    }

    /** Lê um arquivo no formato insumo;quantidade. */
    public static Map<Insumo, Integer> lerEstoque(Path caminho, List<String> avisos) throws ArquivoInvalidoException {
        Map<Insumo, Integer> estoque = new EnumMap<>(Insumo.class);
        for (String[] r : lerLinhas(caminho, 2, avisos)) {
            try {
                Insumo insumo = lerInsumo(r[1]);
                int quantidade = lerNumero(r[2], "quantidade", 0, Integer.MAX_VALUE);
                estoque.put(insumo, quantidade);
            } catch (IllegalArgumentException e) {
                avisos.add(aviso(caminho, Integer.parseInt(r[0]), e.getMessage()));
            }
        }
        return estoque;
    }

    private static boolean modeloValido(String modelo) {
        for (String m : Oficina.MODELOS) {
            if (m.equals(modelo)) {
                return true;
            }
        }
        return false;
    }

    private static Insumo lerInsumo(String texto) {
        for (Insumo insumo : Insumo.values()) {
            if (insumo.name().equals(texto)) {
                return insumo;
            }
        }
        throw new IllegalArgumentException("insumo desconhecido \"" + texto + "\"");
    }

    /** Converte o texto em inteiro e confere os limites; senão lança IllegalArgumentException com o motivo. */
    private static int lerNumero(String texto, String campo, int minimo, int maximo) {
        int valor;
        try {
            valor = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(campo + " não é um número inteiro (\"" + texto + "\")");
        }
        if (valor < minimo || valor > maximo) {
            throw new IllegalArgumentException(campo + " fora dos limites (" + valor + ")");
        }
        return valor;
    }

    private static String aviso(Path caminho, int numeroLinha, String motivo) {
        return caminho.getFileName() + ", linha " + numeroLinha + " ignorada: " + motivo + ".";
    }
}

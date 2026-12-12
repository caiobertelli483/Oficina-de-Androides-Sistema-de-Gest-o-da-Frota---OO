package br.ufjf.oficinadeandroides.arquivo;

import br.ufjf.oficinadeandroides.androide.Androide;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Exporta dados da oficina em CSV na pasta {@code saida/}.
 *
 * <p>Cada exportação gera sempre um arquivo novo, com data e hora no nome
 * (AAAAMMDD_HHMMSS). Se o nome já existir, acrescenta _2, _3, ...
 * Nunca sobrescreve arquivos nem escreve na pasta {@code dados/}.</p>
 *
 * @author Caio Bertelli
 */
public class EscritorCSV {

    private static final Path PASTA_SAIDA = Paths.get("saida");
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    /** Exporta no mesmo formato de dados/androides.csv, para poder ser importado depois. */
    public static Path exportarAndroides(List<Androide> androides) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add("modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade");
        for (Androide a : androides) {
            linhas.add(a.getCodigoCsvModelo() + ";" + a.getNome() + ";" + a.getIdade() + ";" + a.getNivel() + ";"
                    + a.getExperiencia() + ";" + a.getBateria() + ";" + a.getLubrificacao() + ";"
                    + a.getEstabilidade());
        }
        return escrever("androides", linhas);
    }

    /** Exporta com as colunas indicador;valor. */
    public static Path exportarEstatisticas(Map<String, String> indicadores) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add("indicador;valor");
        for (Map.Entry<String, String> indicador : indicadores.entrySet()) {
            linhas.add(indicador.getKey() + ";" + indicador.getValue());
        }
        return escrever("estatisticas", linhas);
    }

    /** Grava as linhas num arquivo novo em saida/ e devolve o caminho usado. */
    private static Path escrever(String prefixo, List<String> linhas) throws IOException {
        Files.createDirectories(PASTA_SAIDA); // cria a pasta se ainda não existir
        String base = prefixo + "_" + LocalDateTime.now().format(FORMATO_DATA);

        Path arquivo = PASTA_SAIDA.resolve(base + ".csv");
        int sufixo = 2;
        while (Files.exists(arquivo)) {
            arquivo = PASTA_SAIDA.resolve(base + "_" + sufixo + ".csv");
            sufixo++;
        }

        // CREATE_NEW garante que um arquivo existente nunca é sobrescrito
        Files.write(arquivo, linhas, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
        return arquivo;
    }
}

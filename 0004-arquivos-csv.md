# ADR 0004 Leitura e escrita de arquivos CSV

Status: Aceita
Data: 2026-12-12
Autor principal: Caio Bertelli (202465563B)
Revisor: Davi Souza Mostaro (202535004)

## Contexto
O sistema carrega `dados/androides.csv` e `dados/estoque.csv` na inicialização, importa androides de outros arquivos e exporta androides e estatísticas. Os arquivos usam `;`, UTF-8 e cabeçalho, e não é permitido usar bibliotecas externas nem JSON. Linhas inválidas devem ser ignoradas e informadas sem travar a leitura, os arquivos de entrada nunca podem ser alterados e cada exportação precisa gerar um arquivo novo em `saida/`.

## Decisão
Para a leitura, criamos a classe `LeitorCSV` no pacote `br.ufjf.oficinadeandroides.arquivo`, com métodos `static`, já que ela não guarda estado. O método privado `lerLinhas(caminho, colunas, avisos)` é a parte genérica: lê o arquivo com `Files.readAllLines` em UTF-8, pula o cabeçalho e as linhas vazias, separa as colunas com `split(";", -1)` e descarta as linhas com quantidade errada de colunas. Os métodos `lerAndroides` e `lerEstoque` só convertem as colunas no objeto certo.

Qualquer erro numa linha (modelo ou insumo desconhecido, número mal formatado, valor fora de 0 a 99) vira uma `IllegalArgumentException`, capturada dentro do laço. A linha é ignorada, o motivo vai para uma `List<String>` de avisos com o número da linha e a leitura continua. Quem mostra os avisos é o `MenuConsole`. Se o arquivo não existir ou estiver vazio, é lançada `ArquivoInvalidoException`.

Para a escrita, a classe `EscritorCSV` grava somente em `saida/`, criada com `Files.createDirectories`. O nome usa `LocalDateTime` no formato `yyyyMMdd_HHmmss`. Se o nome já existir, um laço acrescenta `_2`, `_3` e assim por diante, e a gravação usa `StandardOpenOption.CREATE_NEW`, que recusa sobrescrever um arquivo existente. Os androides são exportados no mesmo formato da entrada, para poderem ser reimportados, e as estatísticas vêm do mesmo `Map` mostrado na tela.

Foi possível criar um leitor genérico em parte: abrir o arquivo, tratar o cabeçalho, separar as colunas e validar a quantidade delas é comum a todos os CSVs. A conversão de cada linha continua específica de cada formato.

## Alternativas consideradas
- **`Scanner` ou `BufferedReader` linha a linha:** funcionaria, mas `readAllLines` deixa o código mais curto e os arquivos do trabalho são pequenos.
- **Imprimir os erros dentro do leitor:** descartada porque misturaria leitura de arquivo com interface e dificultaria reaproveitar o leitor.
- **Rejeitar o arquivo inteiro na primeira linha inválida:** descartada porque o enunciado manda continuar a leitura das demais linhas.
- **Confiar no construtor do `Androide` para os limites:** descartada porque ele satura os valores (120 vira 99) em vez de rejeitar a linha.

## Consequências
- **Positivas:** Cada classe tem uma única responsabilidade: o leitor lê, o escritor escreve e o menu mostra (Responsabilidade Única - SRP). Um novo formato de CSV só precisa de um método que converta as colunas, reaproveitando `lerLinhas` (Aberto/Fechado - OCP). O laço de sufixo junto com `CREATE_NEW` garante que nenhum arquivo é sobrescrito.
- **Negativas:** `readAllLines` carrega o arquivo inteiro na memória, o que é aceitável para o tamanho dos arquivos do trabalho. Nomes com `;` quebrariam o CSV, por isso o menu proíbe esse caractere no cadastro.

## Classes e pacotes afetados
br.ufjf.oficinadeandroides.arquivo.LeitorCSV, br.ufjf.oficinadeandroides.arquivo.EscritorCSV, br.ufjf.oficinadeandroides.excecao.ArquivoInvalidoException, br.ufjf.oficinadeandroides.oficina.Oficina, br.ufjf.oficinadeandroides.oficina.Estatisticas, br.ufjf.oficinadeandroides.main.MenuConsole

# ADR 0007 Tratamento de exceções e entradas inválidas no console

Status: Aceita
Data: 2026-12-13
Autor principal: Caio Bertelli (202465563B)
Revisor: Davi Souza Mostaro (202535004)

## Contexto
O enunciado exige que o sistema nunca seja encerrado por entradas inválidas, sejam digitadas pelo usuário ou lidas de arquivos, e que situações excepcionais sejam informadas ao usuário com a possibilidade de nova tentativa. Várias regras do domínio podem impedir uma ação: androide desativado, requisitos de atividade não atendidos, insumo incompatível com o modelo, falta de estoque no almoxarifado e arquivo CSV ilegível.

## Decisão
Criamos no pacote `br.ufjf.oficinadeandroides.excecao` uma classe base `OficinaException`, que estende `Exception` (exceção verificada), e cinco exceções de domínio que herdam dela: `AndroideDesativadoException`, `RequisitoAtividadeException`, `InsumoIncompativelException`, `EstoqueInsuficienteException` e `ArquivoInvalidoException`. Cada uma recebe no construtor a mensagem que será mostrada ao usuário.

As regras lançam a exceção no ponto em que são verificadas (`Androide`, `Oficina`, `Almoxarifado`, `LeitorCSV`), e somente o `MenuConsole` as captura e exibe a mensagem. As atividades 6 a 12 passam por um único método, `realizarAtividade`, com um único `catch (OficinaException e)`. Como a exceção interrompe a atividade antes de `passarTempo()`, atividades recusadas não consomem tempo.

Para a entrada do teclado, o menu usa `lerOpcao(mensagem, minimo, maximo)`, que lê a linha inteira, converte com `Integer.parseInt` dentro de um `try/catch` e repete a pergunta até receber um número válido no intervalo. O nome do androide também é validado (não pode ser vazio nem conter `;`). Erros de gravação (`IOException`) na exportação também são capturados no menu.

## Alternativas consideradas
- **Exceções independentes, sem classe base:** descartada porque o menu precisaria de um `catch` para cada tipo em todas as atividades, repetindo código.
- **Exceções não verificadas (`RuntimeException`):** descartada porque o compilador não obrigaria o tratamento, e um erro esquecido poderia encerrar o programa.
- **Métodos que devolvem `boolean` ou código de erro:** descartada porque perderia o motivo da recusa, que o enunciado manda informar ao usuário.
- **`Scanner.nextInt()` para ler números:** descartada porque um texto inválido lança `InputMismatchException` e deixa a linha no buffer, causando repetição infinita da mesma mensagem.

## Consequências
- **Positivas:** O tratamento fica concentrado no `MenuConsole` e as regras de negócio não imprimem nada (Responsabilidade Única - SRP). Novas exceções de domínio podem ser criadas estendendo `OficinaException` sem alterar o `catch` do menu (Aberto/Fechado - OCP). O polimorfismo das exceções permite tratar todas da mesma forma.
- **Negativas:** As assinaturas dos métodos ficam com vários `throws`, e a hierarquia acrescenta uma classe que não estava na divisão original. Por depender só das mensagens, o menu não reage de forma diferente a cada tipo de erro (por exemplo, não sugere repor o estoque automaticamente).

## Classes e pacotes afetados
br.ufjf.oficinadeandroides.excecao.OficinaException, br.ufjf.oficinadeandroides.excecao.AndroideDesativadoException, br.ufjf.oficinadeandroides.excecao.RequisitoAtividadeException, br.ufjf.oficinadeandroides.excecao.InsumoIncompativelException, br.ufjf.oficinadeandroides.excecao.EstoqueInsuficienteException, br.ufjf.oficinadeandroides.excecao.ArquivoInvalidoException, br.ufjf.oficinadeandroides.oficina.Oficina, br.ufjf.oficinadeandroides.main.MenuConsole, br.ufjf.oficinadeandroides.arquivo.LeitorCSV

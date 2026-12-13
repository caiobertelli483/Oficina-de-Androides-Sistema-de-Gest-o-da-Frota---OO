# ADR 0002 – Habilidades especiais

Status: Proposta
Data: 2026-12-10
Autor principal: Davi Souza Mostaro (202535004)
Revisor: Heitor Tetzner Pereira (MATRÍCULA)

## Contexto
Cinco habilidades pertencem apenas a parte dos modelos: Voador (Falcão e
Falcão Orbital), Holográfico (Holo), Submersível (Nautilus), AutoReparável
(Titã) e Autodidata (só Falcão Orbital). Usar uma habilidade exige androide
ativo e conta como atividade para a passagem do tempo; uma tentativa recusada
não conta. A Autodidata só pode ser usada uma vez por faixa de 10 níveis
(0–9, 10–19, 20–29, ...).

## Decisão
Cada habilidade é uma interface do pacote `habilidade` com um único método:
`Voador.voar()`, `Holografico.projetarHolograma()`, `Submersivel.submergir()`,
`AutoReparavel.executarAutoReparo()` e `Autodidata.aprenderPorReforco()`.
`Falcao` implementa `Voador` (e `FalcaoOrbital` herda esse método),
`Holo`, `Nautilus` e `Tita` implementam a sua, e `FalcaoOrbital` também
implementa `Autodidata`.

Recusas são sinalizadas por exceção verificada, não por retorno booleano:
todos os métodos declaram `throws AndroideDesativadoException` e
`aprenderPorReforco()` declara também `RequisitoAtividadeException`.
Cada implementação começa com `validarAtivo()`, herdado de `Androide`, e
termina com `registrarAtividadeRealizada(false)`, o que também libera uma
recarga bloqueada por recarga consecutiva.

A `Oficina` descobre as habilidades de um androide com `instanceof` nas
interfaces (`getHabilidades`) e `usarHabilidade(androide, habilidade)` recusa
com `RequisitoAtividadeException` se ele não a possui. Só depois de o método
da habilidade terminar sem exceção ela chama `passarTempo()`.

Interfaces não guardam estado, então a trava fica em `FalcaoOrbital`, no
atributo `Set<Integer> faixasReforcoUsadas`. A faixa é `nivel / 10`, lida
**antes** de somar os 40 pontos de experiência (que podem subir de nível).
Se a faixa já está no conjunto, lança `RequisitoAtividadeException`.

## Alternativas consideradas
- Classe abstrata `Habilidade` ou herança entre modelos: Java não tem
  herança múltipla, e o Falcão Orbital precisa de duas habilidades.
- Método `usarHabilidade()` único na `Androide` com `switch` por modelo:
  viola aberto/fechado e força modelos sem habilidade a herdar um método vazio.
- Retornar `boolean` em vez de lançar exceção: a falha passaria despercebida
  e o tempo poderia ser contado por engano.
- Guardar só um `int` com a última faixa usada: funcionaria, pois o nível
  nunca diminui. Preferimos o `Set` por seguir o diagrama UML e deixar a
  regra explícita ("faixas já usadas").

## Consequências
+ Cada modelo implementa apenas o que possui (segregação de interfaces).
+ A regra "recusa não conta tempo" decorre do fluxo de exceções.
+ `getHabilidades` usa as interfaces, então o menu só oferece o que o
  androide realmente sabe fazer.
- A `Oficina` ainda tem um `switch` sobre o nome da habilidade, com `cast`
  para cada interface: uma habilidade nova exige alterar a `Oficina`.
- As habilidades que somam 10 à Estabilidade repetem o mesmo corpo em
  `Falcao`, `Holo` e `Nautilus`.
- A trava existe só no `FalcaoOrbital`; outro modelo autodidata futuro
  teria de repeti-la.

## Classes e pacotes afetados
habilidade.Voador, Holografico, Submersivel, AutoReparavel, Autodidata;
androide.Androide, Falcao, FalcaoOrbital, Holo, Nautilus, Tita;
excecao.AndroideDesativadoException, RequisitoAtividadeException;
oficina.Oficina

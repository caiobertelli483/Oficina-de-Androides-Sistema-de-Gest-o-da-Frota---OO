# ADR 0003 – Passagem do tempo e firmware

Status: Proposta
Data: 2026-12-10
Autor principal: Davi Souza Mostaro (202535004)
Revisor: Caio Bertelli (202465563B)

## Contexto
Cada atividade bem-sucedida consome uma unidade de tempo, e cinco unidades
formam um turno. Ao fim do turno, todo androide ativo sofre desgaste natural
(sem modificador de nível). Consultas, cadastros, importações, exportações,
reposição do almoxarifado e atividades recusadas não consomem tempo. O
Atualizar Firmware não pode ser chamado diretamente, nem pelo menu nem por
outras classes: deve ocorrer sozinho quando o androide sobe de nível.

## Decisão
**Quem conta:** `oficina.RelogioOficina` apenas conta. Guarda `turnoAtual` e
`unidadesNoTurno`, tem a constante `UNIDADES_POR_TURNO = 5` e o método
`avancarUnidadeTempo()`, que devolve `true` quando a unidade fecha o turno.
Ele não conhece `Androide`.

**Quem aplica o desgaste:** a `Oficina` possui o relógio. Cada atividade
(`treinar`, `mapearSetor`, `lubrificar`, `usarHabilidade`, ...) executa a ação
no androide e só então chama o método privado `passarTempo()`; se a ação lançou
exceção, o fluxo é interrompido antes e o tempo não passa. Quando o relógio
indica fim de turno, `passarTempo()` percorre a frota e chama
`sofrerDesgasteTurno()` em cada androide. Esse método é um *Template Method*
da `Androide`: ignora androides desativados e aplica os valores que cada
modelo informa em `getDesgasteBateriaTurno()`, `getDesgasteLubrificacaoTurno()`
e `getDesgasteEstabilidadeTurno()`. A integridade não é guardada: 
`getIntegridade()` a calcula a cada consulta, então o androide é desativado
assim que algum atributo chega a 0. Cada método de atividade devolve
`true` se o turno terminou, para o menu avisar o usuário.

**Firmware:** `Androide.aplicarBeneficioFirmware()` é `protected abstract`, e
cada modelo define o seu benefício. Ele é chamado apenas dentro de
`adicionarExperiencia(ganho)` (também `protected`): enquanto a experiência
acumulada for 100 ou mais e o nível for menor que 99, subtrai 100, sobe um
nível e aplica o firmware, mantendo o excedente. Um único ganho grande pode
portanto disparar várias atualizações. Nenhum método público nem o menu
chegam ao firmware.

## Alternativas consideradas
- Atributos `static` para o tempo: dificultam testes e reinício do estado.
- Contador dentro de cada androide: o tempo é da oficina, não do androide.
- Relógio aplicando o desgaste: ele passaria a conhecer `Androide` e a
  acumular duas responsabilidades.
- Método `atualizarFirmware()` público com verificação de chamador: frágil e
  impossível de garantir; esconder o gatilho é mais seguro.
- Guardar a integridade como atributo: exigiria recalculá-la após cada
  alteração e permitiria valores desatualizados.

## Consequências
+ Relógio simples e testável isoladamente (responsabilidade única).
+ Atividade recusada não conta tempo, pois a exceção interrompe o fluxo
  antes de `passarTempo()`.
+ O firmware só é alcançável por ganho de experiência, e cada modelo
  informa apenas a sua tabela (polimorfismo).
- `Oficina.getRelogio()` é público: quem o chamasse poderia usar
  `avancarUnidadeTempo()` e fechar um turno sem aplicar o desgaste.
- `protected` também dá acesso a classes do mesmo pacote `androide`; a
  garantia de que ninguém chama o firmware é uma convenção, não do compilador.
- Cada atividade da `Oficina` precisa lembrar de chamar `passarTempo()`
  (esquecer uma quebra a contagem).

## Classes e pacotes afetados
oficina.RelogioOficina, oficina.Oficina; androide.Androide e os modelos
(`aplicarBeneficioFirmware`, métodos de desgaste)

# ADR 0006 – Representação do almoxarifado

Status: Proposta
Data: 2026-12-10
Autor principal: Davi Souza Mostaro (202535004)
Revisor: Heitor Tetzner Pereira (202535008)

## Contexto
O sistema precisa guardar a quantidade de cada um dos 7 insumos, retirar uma
unidade a cada lubrificação, informar o problema (sem encerrar) quando não há
estoque e repor todo insumo com menos de 3 unidades (+5). A compatibilidade
entre insumo e modelo não é herdada: o Falcão Orbital não usa Óleo Sintético
Leve, embora seja um Falcão.

## Decisão
Os insumos são o enum `Insumo`, que guarda apenas o bônus de lubrificação
(`getBonusLubrificacao()`, atributo `final`). A classe `Almoxarifado` mantém
um `EnumMap<Insumo, Integer>` privado e final, iniciado com 0 para todos os
insumos, e expõe `retirar(insumo)`, `repor()`, `getQuantidade(insumo)` e
`definirQuantidade(insumo, qtd)`. A reposição percorre `Insumo.values()`,
usando as constantes `LIMITE_REPOSICAO` (3) e `QUANTIDADE_REPOSTA` (5).
`retirar` lança `EstoqueInsuficienteException` quando não há unidade, e
`definirQuantidade` rejeita valores negativos com `IllegalArgumentException`,
para que uma linha ruim do CSV possa ser ignorada pelo leitor.

A compatibilidade fica fora do almoxarifado e do enum: `Androide` declara
`aceitaInsumo(insumo)` como método `protected abstract`, e cada modelo o
implementa com a sua lista (o Kit de Manutenção é aceito por todos).
`FalcaoOrbital` o sobrescreve para excluir o Óleo Sintético Leve, em vez de
herdar o do `Falcao`.

Lubrificar é dividido em duas camadas. `Androide.lubrificar(insumo)` valida,
nesta ordem, androide ativo, Lubrificação < 90 e insumo aceito (lançando
`AndroideDesativadoException`, `RequisitoAtividadeException` ou
`InsumoIncompativelException`), e então aplica o bônus. `Oficina.lubrificar`
confere antes se há estoque (`getQuantidade`), chama o androide, só então
retira a unidade com `retirar` e por fim chama `passarTempo()`.

## Alternativas consideradas
- `HashMap`: funciona, mas `EnumMap` restringe as chaves ao enum.
- Atributo `quantidade` dentro de `Insumo`: mistura o tipo com o estado do
  estoque, que pertence à oficina.
- Guardar os modelos compatíveis em cada `Insumo`: exigiria um enum de
  modelos, que o grupo não criou.
- `retirar` devolvendo `boolean`: a falha passaria despercebida.
- Retirar do estoque antes de lubrificar: gastaria insumo de uma
  lubrificação que o androide poderia recusar.

## Consequências
+ Só o `Almoxarifado` altera quantidades (encapsulamento).
+ Iniciar todos com 0 faz a reposição cobrir insumos ausentes do CSV.
+ Cada modelo decide o que aceita, sem `if/switch` por modelo (polimorfismo).
- A regra de compatibilidade fica espalhada nas subclasses de `Androide`.
- `Androide.lubrificar` é público e não conhece o estoque: se for chamado
  fora da `Oficina`, lubrifica sem consumir insumo.
- A `Oficina` confere o estoque e `retirar` confere de novo: a verificação
  é duplicada, e a ordem (conferir, lubrificar, retirar) é convenção da
  `Oficina`, não garantida pelo compilador.
- `Oficina.getAlmoxarifado()` é público, então `retirar` pode ser chamado
  sem passar pela `Oficina`.

## Classes e pacotes afetados
almoxarifado.Insumo, almoxarifado.Almoxarifado; androide.Androide e modelos
(`aceitaInsumo`, `lubrificar`); oficina.Oficina;
excecao.EstoqueInsuficienteException, InsumoIncompativelException

# ADR 0001 Hierarquia de modelos e estados dos androides

Status: Aceita
Data: 2026-12-11
Autor principal: Heitor Tetzner Pereira (202535008)
Revisor: Nome do Integrante 3 (Matrícula)

## Contexto
O sistema precisa representar seis modelos de androides (Falcão, Falcão Orbital, Holo, Sentinela, Nautilus e Titã), sendo que nenhum objeto pode ser instanciado como um "Androide" genérico. Além disso, o Falcão Orbital compartilha os mesmos atributos e valores de atividades do Falcão comum, mas possui habilidades e regras de lubrificação próprias. Também é exigido o uso de enumeradores (Enum) para representar os estados de integridade, bateria, lubrificação e estabilidade.

## Decisão
Criamos a classe abstrata `Androide` no pacote `br.ufjf.oficinadeandroides.androide` para centralizar os atributos vitais, o cálculo da integridade, o modificador de nível e a lógica comum das atividades. Cada modelo concreto herda de `Androide` e implementa métodos abstratos que fornecem os valores específicos da sua tabela de custos, ganhos e insumos aceitos.

Para o Falcão Orbital, decidimos que a classe `FalcaoOrbital` estende `Falcao` (herança em dois níveis), reaproveitando todos os valores das atividades e a habilidade `voar()`, mas sobrescrevendo o método `aceitaInsumo(Insumo)` para impedir o uso de Óleo Sintético Leve e aceitar Lubrificante de Grafite.

Para os estados, criamos os quatro enumeradores obrigatórios (`EstadoIntegridade`, `EstadoBateria`, `EstadoLubrificacao` e `EstadoEstabilidade`) e uma interface `EstadoAtributo` com um método padrão (`default`) para formatar a exibição dos valores no console.

## Alternativas consideradas
- **Fazer `FalcaoOrbital` herdar direto de `Androide`:** descartada porque obrigaria a duplicar todos os valores de atividades, desgaste e a implementação de `voar()` da classe `Falcao`.
- **Criar uma superclasse para os enumeradores de estado:** descartada porque, em Java, todo `enum` já estende `java.lang.Enum` implicitamente e a linguagem não permite herança múltipla de classes. O uso da interface `EstadoAtributo` resolveu o reaproveitamento da formatação.
- **Usar um único atributo ou `enum` para o tipo do modelo em vez de subclasses:** descartada porque concentraria vários `if/else` ou `switch` na classe `Androide`, dificultando a adição de habilidades específicas por modelo.

## Consequências
- **Positivas:** Evita repetição de código na execução das atividades e na passagem de turno (princípio Aberto/Fechado - OCP). Novas regras específicas de um modelo ficam isoladas na sua própria subclasse.
- **Negativas:** Aumenta a quantidade de métodos abstratos na classe base `Androide` para retornar os valores de cada tabela, e exige atenção na sobrescrita de `aceitaInsumo` em `FalcaoOrbital` para não herdar indevidamente os insumos do `Falcao` (respeitando a Substituição de Liskov - LSP).

## Classes e pacotes afetados
br.ufjf.oficinadeandroides.androide.Androide, br.ufjf.oficinadeandroides.androide.Falcao, br.ufjf.oficinadeandroides.androide.FalcaoOrbital, br.ufjf.oficinadeandroides.androide.Holo, br.ufjf.oficinadeandroides.androide.Sentinela, br.ufjf.oficinadeandroides.androide.Nautilus, br.ufjf.oficinadeandroides.androide.Tita, br.ufjf.oficinadeandroides.androide.EstadoAtributo, br.ufjf.oficinadeandroides.androide.EstadoIntegridade, br.ufjf.oficinadeandroides.androide.EstadoBateria, br.ufjf.oficinadeandroides.androide.EstadoLubrificacao, br.ufjf.oficinadeandroides.androide.EstadoEstabilidade

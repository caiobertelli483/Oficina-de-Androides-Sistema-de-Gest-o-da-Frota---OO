# ADR 0005 Estratégia de igualdade e prevenção de androides duplicados

Status: Aceita
Data: 2026-12-11
Autor principal: Heitor Tetzner Pereira (202535008)
Revisor: Nome do Integrante 3 (Matrícula)

## Contexto
A especificação determina que androides que possuam todos os atributos iguais devem ser tratados como o mesmo androide, e o sistema não pode manter registros duplicados na frota, seja no carregamento inicial, na importação de CSV ou no cadastro manual.

## Decisão
Sobrescrevemos os métodos `equals(Object)` e `hashCode()` diretamente na classe abstrata `Androide` utilizando `java.util.Objects`. A comparação verifica primeiro se os objetos pertencem exatamente à mesma classe concreta (`getClass() != o.getClass()`), diferenciando os modelos, e em seguida compara todos os atributos de estado e identificação: `nome`, `idade`, `nivel`, `experiencia`, `bateria`, `lubrificacao` e `estabilidade`.

Com isso, a classe `Oficina` consegue verificar a existência de duplicatas usando os métodos padrão das coleções Java (como `contains` na lista da frota) antes de inserir um novo androide.

## Alternativas consideradas
- **Comparar apenas pelo atributo `nome`:** descartada porque o enunciado especifica explicitamente que a igualdade depende de todos os atributos serem iguais, permitindo dois androides com o mesmo nome caso tenham modelo, idade ou atributos vitais diferentes.
- **Fazer a verificação de igualdade manualmente na classe `Oficina`:** descartada porque violaria o encapsulamento e exigiria acessar vários getters fora da entidade, além de não atender ao requisito obrigatório de sobrescrita de `equals` e `hashCode`.

## Consequências
- **Positivas:** Centraliza a regra de igualdade em um único lugar (Responsabilidade Única - SRP) e permite o uso nativo de coleções como `List` e `Set` sem lógica extra de comparação.
- **Negativas:** Como os atributos `nivel`, `experiencia`, `bateria`, `lubrificacao` e `estabilidade` são mutáveis durante a execução das atividades, o `hashCode()` de um androide muda ao longo do tempo. Por isso, a frota na `Oficina` deve ser armazenada em uma `List` (verificando `contains` na inserção) e não em um `HashSet`, evitando que o objeto se perca nos buckets após sofrer alterações.

## Classes e pacotes afetados
br.ufjf.oficinadeandroides.androide.Androide, br.ufjf.oficinadeandroides.oficina.Oficina

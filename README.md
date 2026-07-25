# Sistema de Farmácia (Java)

Simulação de um sistema de gerenciamento de farmácia desenvolvida em **Java**, com foco na aplicação prática de conceitos de Programação Orientada a Objetos: herança, interfaces, polimorfismo, composição e encapsulamento.

Projeto desenvolvido para a faculdade (UENP), como atividade de propor e implementar as funcionalidades de um sistema.

## Sobre o projeto

O sistema simula o fluxo de uma farmácia com três tipos de usuário — **Administrador**, **Atendente** e **Cliente** — cada um com responsabilidades diferentes: cadastro e controle de estoque, realização de vendas, e consulta de medicamentos e histórico de compras.

A execução (`Main.java`) demonstra o fluxo completo passo a passo: login dos usuários, cadastro de medicamentos, atualização de estoque, verificação de validade, realização de uma venda com pagamento e emissão de nota fiscal, e consulta do histórico de compras do cliente. É uma simulação guiada por código — não um menu interativo com input do usuário.

## Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Herança** | `Funcionario` (classe abstrata) é a superclasse de `Administrador` e `Atendente` |
| **Interface** | `IControladorEstoque`, implementada apenas por `Administrador` (nem todo funcionário controla estoque) |
| **Polimorfismo** | `entrarNoSistema()` é abstrato em `Funcionario` e implementado de forma diferente em cada subclasse |
| **Composição** | `Estoque` contém uma lista de `Medicamento`; `Venda` contém uma lista de `Medicamento`; `Cliente` contém uma lista de `Venda` (histórico) |
| **Encapsulamento** | Atributos privados em todas as classes, acessados via getters específicos |

## Estrutura de classes

- **`Funcionario`** *(abstrata)* — base para os tipos de funcionário, define `entrarNoSistema()`
  - **`Administrador`** — cadastra medicamentos, atualiza preços, gera relatórios, gerencia contas e controla estoque (`IControladorEstoque`)
  - **`Atendente`** — realiza vendas e consulta disponibilidade de produtos
- **`Cliente`** — consulta medicamentos, realiza compras e mantém histórico de vendas
- **`Medicamento`** — nome, preço, data de vencimento, fabricante; verifica sua própria validade
- **`Estoque`** — gerencia a lista de medicamentos e a quantidade total
- **`Venda`** — associa produtos vendidos, calcula valor total, emite nota fiscal e aciona o pagamento
- **`Pagamento`** — processa o pagamento e emite comprovante
- **`Main`** — orquestra a simulação completa do fluxo do sistema

## Tecnologias

- Java
- `java.time.LocalDate` (controle de datas de validade e de venda)

## Como rodar o projeto

```bash
git clone https://github.com/matheusperez79/ProjetoJavaFaculdade-SistemaFarmacia.git
cd ProjetoJavaFaculdade-SistemaFarmacia/src

# Compilar
javac *.java

# Executar
java Main
```

A saída no terminal mostra passo a passo a simulação: login dos usuários, cadastro de medicamentos, verificação de validade, uma venda completa com pagamento e nota fiscal, e o histórico de compras do cliente.

## Aprendizados

Este projeto foi meu primeiro contato prático com o uso conjunto de classe abstrata e interface para modelar diferentes níveis de responsabilidade entre tipos de usuário — decidir quando usar herança (comportamento compartilhado, como `entrarNoSistema`) e quando usar interface (capacidade específica, como `controlarEstoque`) foi o principal desafio de design.
# Projeto de Sistema de Farmácia

**Alunos:** [Matheus Inácio Perez, Francisco Sanches e Vinicius Molo]

---

## 1. Descrição do Projeto

Este projeto faz a implementação das funcionalidades no sistema de gerenciamento de farmácia, conforme solicitado na atividade. Ele simula o cadastro de medicamentos, 
o controle de estoque e o processo de venda.

## 2. Classes e Funcionalidades

O projeto está dividido nas seguintes classes principais na pasta `src/`:

* **Funcionario.java** (Classe Abstrata): Molde base para Admin e Atendente.
* **Administrador.java**: Gerencia estoque, preços e contas.
* **Atendente.java**: Realiza vendas e consultas.
* **Cliente.java**: Realiza compras e consulta histórico.
* **Medicamento.java**: Representa um medicamento com validade.
* **Estoque.java**: Gerencia a lista de medicamentos.
* **Venda.java**: Representa a transação de venda.
* **Pagamento.java**: Processa o pagamento da venda.
* **Main.java**: Classe principal para simulação.
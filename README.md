# 🔒 Padrão Singleton – Relatório Financeiro

Este projeto demonstra o uso do **padrão de projeto Singleton** em **Java**, aplicado ao contexto de **relatórios financeiros consolidados**.  
O objetivo é **centralizar a criação e o acesso** a um **único relatório financeiro**, garantindo **consistência de dados, baixo acoplamento** e **fácil manutenção** em sistemas de médio a grande porte.

---

## 📝 O que é o Singleton?

O **Singleton** é um dos **padrões de criação** mais clássicos da **orientação a objetos**.  
Ele garante que **apenas uma instância de uma determinada classe** exista durante todo o ciclo de vida da aplicação, oferecendo **um ponto de acesso global controlado** a esse objeto.

Principais características:
- 🔹 **Unicidade:** Apenas uma instância é criada.
- 🔹 **Acesso global controlado:** Permite acesso seguro e centralizado ao objeto.
- 🔹 **Consistência:** Todas as partes da aplicação compartilham o mesmo estado.

> ✅ Ideal para componentes que **devem possuir estado único** (ex.: configurações globais, gerenciadores de log ou relatórios consolidados).

---

## 💼 Cenário: Relatório Financeiro Consolidado

Neste projeto, o Singleton é utilizado para gerenciar um **relatório financeiro consolidado**, garantindo:

- 📌 **Um único relatório disponível** para todo o sistema.
- 📌 **Controle centralizado** sobre atualizações e consultas.
- 📌 **Coerência das informações**, mesmo quando diversas partes do sistema acessam o relatório.

A classe principal, **`RelatorioFinanceiro`**, mantém e manipula o **conteúdo do relatório financeiro**, impedindo a criação de múltiplas instâncias (e possíveis divergências nos dados).

---


### 🔑 Principais componentes:
- **`RelatorioFinanceiro`** – Classe que implementa o Singleton, armazenando e manipulando o relatório financeiro consolidado.
- **Testes unitários (`RelatorioFinanceiroTest`)** – Validam a unicidade da instância e a consistência do estado.


# 🧠 Estruturas de Dados e Análise de Complexidade (Big-O)

Projeto desenvolvido para explorar, na prática, o funcionamento interno de estruturas de dados e o impacto da complexidade de algoritmos no desempenho de aplicações em Java.

A proposta é implementar e analisar diferentes abordagens de organização de dados, com foco em eficiência, clareza e comportamento computacional.

---

## 🎯 Objetivo

* Explorar o funcionamento interno de estruturas de dados clássicas
* Comparar diferentes estratégias de armazenamento e acesso
* Analisar o impacto da complexidade de algoritmos (Big-O)
* Consolidar boas práticas de modelagem e organização de código

---

## 🧩 Tecnologias Utilizadas

* Java 21+
* Java Collections Framework
* Streams API
* Programação Orientada a Objetos (POO)

---

## 📂 Organização do Projeto

### `array`

Geração e manipulação de coleções numéricas utilizando `Random` e processamento com Streams.

---

### `arrayListLinkedList`

Comparação prática entre `ArrayList` e `LinkedList`, destacando diferenças de desempenho em operações de acesso e modificação.

* `ArrayList`: acesso direto eficiente, com maior custo em inserções/remoções internas
* `LinkedList`: acesso sequencial, com melhor desempenho em inserções/remoções específicas

---

### `lifofifo`

Implementação de uma pilha (LIFO) utilizando estrutura baseada em array.

Operações disponíveis:

* Inserção (`push`)
* Remoção (`pop`)
* Consulta do topo (`peek`)

Todas com complexidade constante.

---

### `node`

Implementação de uma fila (FIFO) baseada em nós encadeados.

Inclui:

* Inserção no final da fila
* Remoção do primeiro elemento
* Percurso completo da estrutura

---

### `mynode`

Implementação manual de uma lista encadeada simples.

Funcionalidades:

* Inserção no início
* Inserção no final
* Impressão sequencial dos elementos

---

### `o`

Exemplos práticos de análise de complexidade:

* Busca linear → O(n)
* Iterações em múltiplas coleções → O(n + m)
* Estruturas de repetição e impacto no desempenho

---

### `ON`

Uso de `HashSet` e operações com Streams, analisando o comportamento de busca e processamento em diferentes cenários.

---

### `record`

Modelagem de dados imutáveis utilizando `record`, combinada com processamento funcional via Streams.

Inclui:

* Filtro de dados
* Transformação de listas
* Geração de saída formatada

---

## 📊 Complexidade (Resumo)

| Operação               | Complexidade |
| ---------------------- | ------------ |
| Acesso em ArrayList    | O(1)         |
| Remoção em ArrayList   | O(n)         |
| Acesso em LinkedList   | O(n)         |
| Inserção em LinkedList | O(1)*        |
| Pilha (push/pop)       | O(1)         |
| Fila (enqueue/dequeue) | O(1)         |
| Busca linear           | O(n)         |
| Operações com Stream   | O(n)         |

* Dependendo da posição da inserção

---

## 📜 Licença

Este projeto está sob a licença MIT.
Uso livre para fins de estudo e aprimoramento técnico.

---

## 👨‍💻 Autor

Bruno Fraga

# Exercício: Agenda de Eventos com Java Time API

Este projeto é uma atividade prática do curso **Full Stack** da **EBAC (Escola Britânica de Artes Criativas e Tecnologia)**.

O objetivo é praticar o uso da moderna API de Data e Hora do Java (`java.time`) e de `Enums` para criar uma agenda de eventos simples e realizar manipulações de datas e fusos horários.

## Descrição da Tarefa

O projeto é dividido em três classes:

### 1. `DiaDaSemana.java`
* Um `enum` simples que define as constantes para os dias da semana (SEGUNDA, TERCA, ...).

### 2. `Evento.java`
* Uma classe (POJO) que representa um evento.
* **Atributos:** `nome` (String), `dataHora` (LocalDateTime) e `diaDaSemana` (Enum).
* **Construtor:** Recebe os três atributos para criar um novo evento.
* **Métodos:** Inclui `exibirEvento()` para imprimir os detalhes de forma formatada.

### 3. `Agenda.java`
* A classe principal (`main`) que executa o exercício.
* **Criação:** Instancia um `Evento` usando uma data e hora específicas (`LocalDateTime.of(...)`).
* **Manipulação:** Utiliza o método `plusDays(5)` para adicionar 5 dias à data do evento e exibe o resultado.
* **Conversão de Fuso Horário:**
    * Define dois `ZoneId` (fusos): `America/Sao_Paulo` (BRT) e `GMT` (UTC).
    * Converte o `LocalDateTime` (que não tem fuso) para um `ZonedDateTime` (data/hora com fuso) assumindo a zona de São Paulo.
    * Usa `.withZoneSameInstant()` para converter o horário de São Paulo para o horário equivalente em GMT.
    * Imprime os resultados formatados no console.

## Conceitos Praticados

* **Enums:** Como criar e usar um tipo enumerado para garantir valores constantes.
* **Java Time API (`java.time`):**
    * `LocalDateTime`: Representa data e hora sem fuso horário.
    * `ZoneId`: Representa um fuso horário (ex: "America/Sao_Paulo").
    * `ZonedDateTime`: Representa uma data e hora *com* fuso horário, crucial para conversões precisas.
    * `DateTimeFormatter`: Usado para "imprimir bonito" as datas (`ofPattern("dd/MM/yyyy")`).
    * `plusDays()`: Método de manipulação de data/hora, demonstrando a imutabilidade da API.

## Como Executar
Este projeto contém três classes. Para rodar o programa, execute o método `main()` da classe `Agenda.java`.
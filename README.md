# Processamento de produtos com expressões lambda em Java

Projeto simples de linha de comando desenvolvido para praticar expressões lambda, *method references* e operações com a API de Streams do Java.

A aplicação lê um arquivo com nomes e preços de produtos, calcula o preço médio e exibe, em ordem alfabética decrescente, os nomes dos produtos que custam menos que a média.

## Conceitos praticados

- expressões lambda;
- *method references*;
- API de Streams;
- operações `map`, `reduce`, `filter`, `sorted` e `toList`;
- ordenação com `Comparator`;
- uso de `List` e `ArrayList`;
- leitura de arquivos com `BufferedReader` e `FileReader`;
- gerenciamento automático de recursos com *try-with-resources*;
- encapsulamento e criação de objetos;
- formatação de valores numéricos.

## Estrutura do projeto

```text
study-lambda-java/
├── files/
│   └── in.txt
├── src/main/java/com/patrick/
│   ├── Main.java
│   └── entities/
│       └── Product.java
└── pom.xml
```

- `Main.java`: lê o arquivo, processa os produtos com streams e apresenta o resultado;
- `Product.java`: representa um produto com nome e preço;
- `files/in.txt`: arquivo de entrada usado como exemplo.

## Formato do arquivo de entrada

Cada linha deve conter o nome e o preço de um produto separados por vírgula:

```csv
TV,900.00
Mouse,50.00
Tablet,350.00
HD Case,80.90
Computer,850.00
Monitor,290.00
```

O preço deve usar ponto como separador decimal.

## Como funciona

1. O programa solicita o caminho do arquivo de entrada.
2. Cada linha é transformada em um objeto `Product`.
3. Uma stream extrai os preços e calcula a média com `reduce`.
4. Outra stream filtra os produtos com preço abaixo da média.
5. Os nomes são ordenados em ordem alfabética decrescente, sem diferenciar letras maiúsculas de minúsculas.
6. O resultado é exibido no terminal.

## Requisitos

- Java 21 ou superior;
- Apache Maven.

## Como executar

Na raiz do projeto, compile a aplicação:

```bash
mvn compile
```

Em seguida, execute a classe principal:

```bash
java -cp target/classes com.patrick.Main
```

Quando solicitado, informe o caminho do arquivo. Por exemplo:

```text
Enter file path: files/in.txt
```

Também é possível abrir o projeto em uma IDE e executar a classe `com.patrick.Main`.

## Resultado esperado

Usando o arquivo `files/in.txt` incluído no projeto, a saída será:

```text
Average price: 420.15
Tablet
Mouse
Monitor
HD Case
```

## Objetivo do projeto

O projeto tem finalidade educacional e demonstra como combinar leitura de arquivos, coleções e programação funcional para filtrar, transformar, reduzir e ordenar dados em Java.

# Lista 6 · Vetores e Strings

Exercícios de vetores (arrays), matrizes simples e manipulação de strings em Java.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Lista 6 da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul). Cada pasta é um exercício independente com um `src/Main.java`.

## Exercícios

| Nº | Pasta | O que faz |
|---|---|---|
| 1 | `1-5inteiros/` | Mostra um vetor fixo de 5 inteiros |
| 2 | `2-InsereInverte/` | Mostra um vetor fixo de 1 a 10 na ordem inversa (o `Scanner` é criado mas não usado) |
| 3 | `3-NotasVetor/` | Lê 4 notas em um vetor, lista e calcula a média |
| 4 | `4-Consoantes/` | Lê 10 letras e mostra só as consoantes |
| 5 | `5-20Inteiros/` | Separa números lidos em vetores de pares e ímpares |
| 6 | `6-NotasMedias/` | Matriz 10 alunos × 4 notas: médias e quantos têm média ≥ 7 |
| 7 | `7- SomaMultNumeros/` | Lê 5 inteiros e mostra soma e produto |
| 8 | `8-Senha/` | Gera senha aleatória alternando consoantes e vogais (tamanho 1 a 25) |
| 9 | `9-VetorFrase/` | Copia um texto para um vetor de `char` e mostra cada posição |
| 10 | `10-Data/` | Lê `dd/mm/aaaa`, valida dia e mês e guarda em um vetor de inteiros |
| 11 | `11-Nomes/` | Separa palavras digitadas com `;` usando `split` |
| 12 | `12- IdadeAltura/` | Idade e altura de 5 pessoas: média de altura e quem está acima dela |
| 13 | `13 - NovoVetor/` | Intercala dois vetores de 10 posições em um terceiro de 20 |
| 14 | `14-MediaAlunos/` | Idade e altura de 30 alunos: quantos têm mais de 13 anos e altura abaixo da média |
| 15 | `15-Grafico/` | Lê 10 valores de 0 a 20 e desenha um gráfico de barras com `#` |

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

A partir da pasta do exercício (use aspas nos nomes com espaço):

```bash
cd 15-Grafico
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No IntelliJ IDEA: **File > Open** na pasta do exercício, marque `src` como *Sources Root* se preciso e rode `Main`.

## Estrutura

```
.
├── 1-5inteiros/src/Main.java
├── ...
└── 15-Grafico/src/Main.java
```

## Problemas conhecidos

- `5-20Inteiros`: o laço de leitura roda só 2 vezes (`i < 2`), apesar de os vetores terem 20 posições (provavelmente ficou assim de um teste).

## Status e próximos passos

Concluído (exercícios de aula). Ideias:

- Ajustar o laço do exercício 5 para 20 leituras
- Validar data com `java.time.LocalDate` (hoje aceita 31/02)
- Testes JUnit para as partes de lógica pura (inverter, intercalar, gerar senha)

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul

# Estrutura de Dados I — Algoritmos de Ordenação (Projeto 1 – Exercícios 2)

Instituto Federal de Goiás (IFG)
Disciplina: Estrutura de Dados I
Professor: Cleyton Peixoto
Aluno: José Carlos Barros Silva

## Descrição dos exercícios

### Exercício 1 — `exercicio1/BubbleSortOtimizado.java`
Bubble Sort otimizado com a variável `trocou`: se uma passagem completa não
faz nenhuma troca, o vetor já está ordenado e o laço é interrompido. O
programa lê um vetor de inteiros digitado (ou usa `{5, 1, 4, 2, 8}` se o
usuário só apertar Enter), mostra cada passagem e exibe o vetor ordenado.

### Exercício 2 — `exercicio2/SelectionSortContador.java`
Selection Sort crescente com contadores de comparações e de trocas. Mostra
que as comparações são sempre n(n-1)/2, enquanto as trocas são no máximo
n-1 (ou seja, O(n)). Inclui uma tabela com vetores aleatórios e em ordem
inversa (pior caso) de tamanhos 10, 100, 1000 e 10000.

### Exercício 3 — `exercicio3/Aluno.java` e `exercicio3/InsertionSortAlunos.java`
- `Aluno.java`: classe com nome e nota (construtor, getters e `toString`).
- `InsertionSortAlunos.java`: Insertion Sort que ordena um vetor de `Aluno`
  pela nota, da maior para a menor (ordenação estável), mostrando o estado
  do vetor a cada inserção (teste de mesa).

## Como compilar e executar

Cada pasta compila sozinha (não há `package`).

```
cd exercicio1
javac *.java
java BubbleSortOtimizado

cd ../exercicio2
javac *.java
java SelectionSortContador

cd ../exercicio3
javac *.java
java InsertionSortAlunos
```

## Estrutura de pastas

```
Codigo/
├── exercicio1/
│   └── BubbleSortOtimizado.java
├── exercicio2/
│   └── SelectionSortContador.java
├── exercicio3/
│   ├── Aluno.java
│   └── InsertionSortAlunos.java
├── Documentacao/      explicação bloco a bloco de cada arquivo .java
├── saidas/            saídas capturadas da execução dos programas
├── Projeto1_Exercicios2-JoseCarlosBarrosSilva.pdf   relatório com as respostas
├── .gitignore
└── README.md
```

## Relatório

O PDF com as respostas (pseudocódigos, códigos, saídas e análises) está na raiz do repositório: [Projeto1_Exercicios2-JoseCarlosBarrosSilva.pdf](Projeto1_Exercicios2-JoseCarlosBarrosSilva.pdf).

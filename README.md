[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/juL8mNP7)
[![Open in Visual Studio Code](https://classroom.github.com/assets/open-in-vscode-2e0aaae1b6195c2367325f4f02e2d04e9abb55f0b24a779b69b11b9e10269abc.svg)](https://classroom.github.com/online_ide?assignment_repo_id=22880994&assignment_repo_type=AssignmentRepo)
# AEDs II: Complexidade e métodos de ordenação
Atividade prática da disciplina de AEDs II com foco na análise de complexidade de algoritmos e implementação de métodos de ordenação.

## Aluno

* Matheus Pretti de Oliva

## Objetivo da atividade

Implementar e comparar os algoritmos de ordenação:

- Bubble Sort
- Insertion Sort
- Selection Sort
- Mergesort

Todos implementados de forma genérica com a interface `IOrdenador<T>`, registrando:

- comparações
- movimentações
- tempo de ordenação (ms)

Além disso, o sistema permite que o usuário escolha, por menu no terminal, qual estratégia de ordenação deseja executar.

## Arquivos principais

- `src/App.java`
- `src/IOrdenador.java`
- `src/BubbleSort.java`
- `src/InsertionSort.java`
- `src/SelectionSort.java`
- `src/Mergesort.java`

## Funcionamento

Ao executar o programa, um menu é exibido com as opções de algoritmos disponíveis:

- 1 - BubbleSort
- 2 - InsertionSort
- 3 - SelectionSort
- 4 - Mergesort
- 0 - Sair

Após a escolha, o sistema gera vetores de teste e exibe:

- vetor original
- vetor ordenado
- número de comparações
- número de movimentações
- tempo de ordenação em milissegundos

## Execução

Na raiz do projeto:

1. `chcp 65001`
2. `javac -encoding UTF-8 .\src\*.java`
3. `java -cp .\src App`

Se estiver usando PowerShell, também pode configurar a saída UTF-8 antes de compilar:

`[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()`




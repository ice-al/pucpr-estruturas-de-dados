# Métodos de Pesquisa e Ordenação em Estruturas de Dados

Disciplina do curso de Análise e Desenvolvimento de Sistemas da PUCPR (2026/1). Sistema de recomendação de livros em Java baseado em grafos: cada livro é um nó e as arestas ligam livros relacionados.

## Como executar

```bash
cd src
javac sistema/recomendacao/*.java
java sistema.recomendacao.Main
```

## Atividade Somativa 1

Grafo com lista de adjacência (`HashMap<Livro, Set<Livro>>`) e operações de inclusão e remoção de livros e relações. As recomendações usam busca em largura (BFS) com profundidade máxima, ignorando livros já lidos, e também filtram por gênero ou partem de um livro específico.

## Atividade Somativa 2

Nova estratégia de recomendação com o algoritmo de Dijkstra, que ordena os livros pela distância no grafo a partir de um livro de origem, mostrando primeiro os mais próximos.

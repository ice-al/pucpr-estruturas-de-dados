// Somativa 2 Estrutura de Dados
// Alice Fernanda Soldi Nardelli

package sistema.recomendacao;

import java.util.*;

//Classe que representa rede de livros interligados, um livro recomenda o outro A-B
public class GrafoLivros {

    // Estrutura central do grafo
    private HashMap<Livro, Set<Livro>> adjacencias;

    public GrafoLivros() {
        adjacencias = new HashMap<>();
    }

    // Gerenciamento de nós da rede
    //Adiciona um livro ao grafo (sem arestas). Se o livro já existir, não faz nada.
    public void adicionarLivro(Livro livro) {
        adjacencias.putIfAbsent(livro, new HashSet<>());
    }

    //Remove um livro e todas as arestas associadas a ele.
    public void removerLivro(Livro livro) {
        // Remove o livro das listas de adjacência dos vizinhos
        Set<Livro> vizinhos = adjacencias.getOrDefault(livro, new HashSet<>());
        for (Livro vizinho : vizinhos) {
            adjacencias.getOrDefault(vizinho, new HashSet<>()).remove(livro);
        }
        adjacencias.remove(livro);
    }

    // Gerenciamento de arestas
    //Adiciona uma relação bidirecional de recomendação entre dois livros. Ambos os livros são inseridos no grafo se ainda não existirem.
    public void adicionarRelacao(Livro a, Livro b) {
        adicionarLivro(a);
        adicionarLivro(b);
        adjacencias.get(a).add(b);
        adjacencias.get(b).add(a);
    }

    // Remove a relação de recomendação entre dois livros.
    public void removerRelacao(Livro a, Livro b) {
        adjacencias.getOrDefault(a, new HashSet<>()).remove(b);
        adjacencias.getOrDefault(b, new HashSet<>()).remove(a);
    }

    //Verifica se dois livros possuem relação direta.
    public boolean existeRelacao(Livro a, Livro b) {
        return adjacencias.getOrDefault(a, new HashSet<>()).contains(b);
    }

    // Consultas
    //Retorna os vizinhos diretos (recomendações imediatas) de um livro.
    public Set<Livro> getVizinhos(Livro livro) {
        return Collections.unmodifiableSet(
                adjacencias.getOrDefault(livro, new HashSet<>())
        );
    }

    //Retorna todos os livros cadastrados no grafo.
    public Set<Livro> getTodosLivros() {
        return Collections.unmodifiableSet(adjacencias.keySet());
    }

    //Retorna o número de livros (nós) no grafo.
    public int totalLivros() {
        return adjacencias.size();
    }

    //Retorna o número de arestas (relações) no grafo. Como o grafo é não-direcionado, divide por 2 para não contar dobrado.
    public int totalRelacoes() {
        int soma = 0;
        for (Set<Livro> vizinhos : adjacencias.values()) {
            soma += vizinhos.size();
        }
        return soma / 2;
    }
    // Retorna o mapa de adjacências
    public HashMap<Livro, Set<Livro>> getAdjacencias() {
        return adjacencias;
    }

    // Algoritmo de Dijkstra
// Retorna um mapa com a distância mínima de origem
    public static Map<Livro, Integer> djikstraSimples(HashMap<Livro, Set<Livro>> grafo, Livro origem) {
        Map<Livro, Integer> distancias = new HashMap<>();
        Queue<Livro> fila = new LinkedList<>();

        distancias.put(origem, 0); // como não temos pesos entre os nós, o peso padrão é 0
        fila.add(origem);

        while (!fila.isEmpty()) {
            Livro atual = fila.poll();
            int distanciaAtual = distancias.get(atual);

            for (Livro vizinho : grafo.getOrDefault(atual, new HashSet<>())) {
                if (!distancias.containsKey(vizinho)) {
                    distancias.put(vizinho, distanciaAtual + 1);
                    fila.add(vizinho);
                }
            }
        }
        return distancias;
    }

    // Busca Largura usada pelo sistema de recomendação
    // Busca livros relacionados a partir de um livro de origem, pulando os que já foram lidos.
    public List<Livro> bfs(Livro origem, int profundidadeMaxima, Set<Livro> jaLidos) {
        List<Livro> resultado = new ArrayList<>();
        if (!adjacencias.containsKey(origem)) return resultado;

        Queue<Livro> fila = new LinkedList<>();
        Map<Livro, Integer> visitados = new HashMap<>();

        fila.add(origem);
        visitados.put(origem, 0);

        while (!fila.isEmpty()) {
            Livro atual = fila.poll();
            int nivelAtual = visitados.get(atual);

            if (nivelAtual >= profundidadeMaxima) continue;

            for (Livro vizinho : adjacencias.getOrDefault(atual, new HashSet<>())) {
                if (!visitados.containsKey(vizinho)) {
                    visitados.put(vizinho, nivelAtual + 1);
                    fila.add(vizinho);

                    // Só inclui no resultado se não foi lido
                    if (!jaLidos.contains(vizinho) && !vizinho.equals(origem)) {
                        resultado.add(vizinho);
                    }
                }
            }
        }

        return resultado;
    }

    // Exibição
    //Imprime a lista de adjacências do grafo de forma legível.
    public void exibirGrafo() {
        System.out.println("============================================================");
        System.out.println("  GRAFO DE LIVROS — Lista de Adjacências");
        System.out.println("============================================================");
        System.out.printf("  Total de livros : %d%n", totalLivros());
        System.out.printf("  Total de relações: %d%n%n", totalRelacoes());

        List<Livro> livrosOrdenados = new ArrayList<>(adjacencias.keySet());
        livrosOrdenados.sort(Comparator.comparing(Livro::getTitulo));

        for (Livro livro : livrosOrdenados) {
            System.out.println("  Livro: " + livro);
            List<Livro> vizinhos = new ArrayList<>(adjacencias.get(livro));
            vizinhos.sort(Comparator.comparing(Livro::getTitulo));
            if (vizinhos.isEmpty()) {
                System.out.println("    → (sem recomendações)");
            } else {
                for (Livro v : vizinhos) {
                    System.out.println("    → " + v);
                }
            }
            System.out.println();
        }
        System.out.println("============================================================");
    }
}

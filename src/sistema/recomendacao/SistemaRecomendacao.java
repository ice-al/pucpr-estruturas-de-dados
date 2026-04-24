// Somativa 2 Estrutura de Dados
// Alice Fernanda Soldi Nardelli

package sistema.recomendacao;

import java.util.*;

// Sistema que sugere livros com base no que o usuário já leu, no gênero favorito ou em um livro específico.
public class SistemaRecomendacao {

    private GrafoLivros grafo;

    public SistemaRecomendacao(GrafoLivros grafo) {
        this.grafo = grafo;
    }

    // Estratégia 1 — Por leituras anteriores (BFS multi-origem)
    // Sugere livros com base no que o usuário já leu, sem repetir os que ele já conhece.
    public List<Livro> recomendarPorLeituras(List<Livro> livrosLidos,
                                             int profundidade,
                                             int limite) {
        Set<Livro> jaLidos = new HashSet<>(livrosLidos);
        // Mapa auxiliar: livro sugerido → frequência com que aparece no BFS
        Map<Livro, Integer> frequencia = new LinkedHashMap<>();

        for (Livro lido : livrosLidos) {
            List<Livro> sugestoes = grafo.bfs(lido, profundidade, jaLidos);
            for (Livro sugestao : sugestoes) {
                frequencia.merge(sugestao, 1, Integer::sum);
            }
        }

        // Ordena pelo maior número de ocorrências (livros mais "conectados" aos lidos)
        List<Map.Entry<Livro, Integer>> entradas = new ArrayList<>(frequencia.entrySet());
        entradas.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        List<Livro> resultado = new ArrayList<>();
        for (Map.Entry<Livro, Integer> entrada : entradas) {
            if (resultado.size() >= limite) break;
            resultado.add(entrada.getKey());
        }
        return resultado;
    }
    // Estratégia 2 — Por gênero favorito
    // Descobre o gênero favorito do usuário e sugere livros desse mesmo gênero que ele ainda não leu.     * Detecta o gênero mais frequente nos livros lidos e sugere livros
    public List<Livro> recomendarPorGenero(List<Livro> livrosLidos, int limite) {
        if (livrosLidos.isEmpty()) return Collections.emptyList();

        // Conta gêneros
        Map<String, Integer> contadorGeneros = new HashMap<>();
        for (Livro livro : livrosLidos) {
            contadorGeneros.merge(livro.getGenero(), 1, Integer::sum);
        }

        // Gênero mais frequente
        String generoFavorito = contadorGeneros.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");

        Set<Livro> jaLidos = new HashSet<>(livrosLidos);
        List<Livro> resultado = new ArrayList<>();

        List<Livro> todosOrdenados = new ArrayList<>(grafo.getTodosLivros());
        todosOrdenados.sort(Comparator.comparing(Livro::getTitulo));

        for (Livro livro : todosOrdenados) {
            if (resultado.size() >= limite) break;
            if (!jaLidos.contains(livro) && livro.getGenero().equals(generoFavorito)) {
                resultado.add(livro);
            }
        }
        return resultado;
    }

    // Estratégia 3 — Por livro específico
    // Retorna os livros diretamente ligados a um livro específico no grafo.     * Retorna as recomendações diretas de um livro específico.
    public List<Livro> recomendarPorLivro(Livro livro, int limite) {
        List<Livro> vizinhos = new ArrayList<>(grafo.getVizinhos(livro));
        vizinhos.sort(Comparator.comparing(Livro::getTitulo));
        return vizinhos.subList(0, Math.min(limite, vizinhos.size()));
    }
    // Estratégia 4 — Por Dijkstra
    public List<Livro> recomendarPorDijkstra(Livro origem, int limite) {
        Map<Livro, Integer> distancias =
                GrafoLivros.djikstraSimples(grafo.getAdjacencias(), origem);

        List<Map.Entry<Livro, Integer>> entradas = new ArrayList<>(distancias.entrySet());
        entradas.removeIf(e -> e.getKey().equals(origem));
        entradas.sort(Map.Entry.comparingByValue());

        List<Livro> resultado = new ArrayList<>();
        for (Map.Entry<Livro, Integer> entrada : entradas) {
            if (resultado.size() >= limite) break;
            resultado.add(entrada.getKey());
        }
        return resultado;
    }

    // Exibe a distância de cada livro recomendado
    public void exibirRecomendacoesDijkstra(Livro origem, int limite) {
        Map<Livro, Integer> distancias =
                GrafoLivros.djikstraSimples(grafo.getAdjacencias(), origem);

        List<Map.Entry<Livro, Integer>> entradas = new ArrayList<>(distancias.entrySet());
        entradas.removeIf(e -> e.getKey().equals(origem));
        entradas.sort(Map.Entry.comparingByValue());

        System.out.println("\n  ┌─ Recomendações por Dijkstra — origem: \"" + origem.getTitulo() + "\"");
        System.out.println("  │  (menor distância = maior afinidade)");
        if (entradas.isEmpty()) {
            System.out.println("  │  (Nenhum livro alcançável a partir desta origem)");
        } else {
            int exibidos = 0;
            for (Map.Entry<Livro, Integer> entrada : entradas) {
                if (exibidos >= limite) break;
                System.out.printf("  │  distância %d → %s%n",
                        entrada.getValue(), entrada.getKey());
                exibidos++;
            }
        }
        System.out.println("  └─────────────────────────────────────────────────────");
    }

    // Utilitário de exibição
    public static void exibirRecomendacoes(String titulo, List<Livro> livros) {
        System.out.println("\n  ┌─ " + titulo);
        if (livros.isEmpty()) {
            System.out.println("  │  (Nenhuma recomendação encontrada)");
        } else {
            for (int i = 0; i < livros.size(); i++) {
                System.out.printf("  │  %d. %s%n", i + 1, livros.get(i));
            }
        }
        System.out.println("  └─────────────────────────────────────────────────────");
    }
}

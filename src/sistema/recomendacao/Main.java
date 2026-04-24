// Somativa 2 Estrutura de Dados
// Alice Fernanda Soldi Nardelli

package sistema.recomendacao;

import java.util.Arrays;
import java.util.List;

// Classe principal que demonstra o sistema de recomendação de livros funcionando. * Classe principal — demonstra o funcionamento do sistema de recomendação.
public class Main {

    public static void main(String[] args) {

        // CRIAÇÃO DOS LIVROS
        Livro hobbit = new Livro("O Hobbit", "J.R.R. Tolkien", "Fantasia", 1937);
        Livro senhorAneis = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 1954);
        Livro silmarillion = new Livro("O Silmarillion", "J.R.R. Tolkien", "Fantasia", 1977);
        Livro narnia = new Livro("As Crônicas de Nárnia", "C.S. Lewis", "Fantasia", 1950);
        Livro fundacao = new Livro("Fundação", "Isaac Asimov", "Ficção Cient.", 1951);
        Livro dunas = new Livro("Duna", "Frank Herbert", "Ficção Cient.", 1965);
        Livro neuromancer = new Livro("Neuromancer", "William Gibson", "Ficção Cient.", 1984);
        Livro jogoDaRainha = new Livro("O Jogo da Rainha", "Colleen Oakes", "Fantasia", 2015);
        Livro crime = new Livro("Crime e Castigo", "Fiódor Dostoiévski", "Romance", 1866);
        Livro orgulho = new Livro("Orgulho e Preconceito", "Jane Austen", "Romance", 1813);
        Livro cemAnos = new Livro("Cem Anos de Solidão", "Gabriel García Márquez", "Romance", 1967);
        Livro mestre = new Livro("O Mestre e Margarida", "Mikhail Bulgakov", "Romance", 1967);
        Livro oAlquimista = new Livro("O Alquimista", "Paulo Coelho", "Romance", 1988);
        Livro brave = new Livro("Admirável Mundo Novo", "Aldous Huxley", "Ficção Cient.", 1932);

        // CRIAÇÃO DO GRAFO
        GrafoLivros grafo = new GrafoLivros();

        // Adiciona todos os livros como nós
        Livro[] todosLivros = {hobbit, senhorAneis, silmarillion, narnia,
                fundacao, dunas, neuromancer, jogoDaRainha,
                crime, orgulho, cemAnos, mestre, oAlquimista, brave};
        for (Livro livro : todosLivros) {
            grafo.adicionarLivro(livro);
        }

        // DEFINIÇÃO DAS RELAÇÕES (arestas do grafo)
        //    Regra: cada livro tem pelo menos 2 recomendações

        // Fantasia — Tolkien e conexões
        grafo.adicionarRelacao(hobbit, senhorAneis);
        grafo.adicionarRelacao(hobbit, silmarillion);
        grafo.adicionarRelacao(hobbit, narnia);
        grafo.adicionarRelacao(senhorAneis, silmarillion);
        grafo.adicionarRelacao(senhorAneis, narnia);
        grafo.adicionarRelacao(silmarillion, jogoDaRainha);
        grafo.adicionarRelacao(narnia, jogoDaRainha);

        // Ficção científica
        grafo.adicionarRelacao(fundacao, dunas);
        grafo.adicionarRelacao(fundacao, brave);
        grafo.adicionarRelacao(dunas, neuromancer);
        grafo.adicionarRelacao(neuromancer, brave);
        grafo.adicionarRelacao(brave, dunas);

        // Romance clássico e moderno
        grafo.adicionarRelacao(crime, mestre);
        grafo.adicionarRelacao(crime, cemAnos);
        grafo.adicionarRelacao(orgulho, cemAnos);
        grafo.adicionarRelacao(orgulho, oAlquimista);
        grafo.adicionarRelacao(cemAnos, mestre);
        grafo.adicionarRelacao(cemAnos, oAlquimista);
        grafo.adicionarRelacao(mestre, oAlquimista);

        // Pontes entre gêneros (fantasia ↔ romance / ficção ↔ romance)
        grafo.adicionarRelacao(narnia, oAlquimista);   // jornada espiritual
        grafo.adicionarRelacao(fundacao, crime);         // questões filosóficas

        // EXIBIÇÃO DO GRAFO
        grafo.exibirGrafo();

        // SISTEMA DE RECOMENDAÇÃO
        SistemaRecomendacao sistema = new SistemaRecomendacao(grafo);

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║          SISTEMA DE RECOMENDAÇÃO DE LIVROS               ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        // Usuário leu Hobbit e Fundação
        List<Livro> leidosPorA = Arrays.asList(hobbit, fundacao);
        System.out.println("\n  Usuário A leu: " + leidosPorA);

        List<Livro> recA1 = sistema.recomendarPorLeituras(leidosPorA, 2, 5);
        SistemaRecomendacao.exibirRecomendacoes(
                "Sugestões por leituras anteriores (BFS prof. 2)", recA1);

        List<Livro> recA2 = sistema.recomendarPorGenero(leidosPorA, 4);
        SistemaRecomendacao.exibirRecomendacoes(
                "Sugestões pelo gênero favorito", recA2);

        // Usuário leu apenas Crime e Castigo
        List<Livro> leidosPorB = Arrays.asList(crime);
        System.out.println("\n  Usuário B leu: " + leidosPorB);

        List<Livro> recB1 = sistema.recomendarPorLivro(crime, 5);
        SistemaRecomendacao.exibirRecomendacoes(
                "Recomendações diretas de \"Crime e Castigo\"", recB1);

        List<Livro> recB2 = sistema.recomendarPorLeituras(leidosPorB, 3, 5);
        SistemaRecomendacao.exibirRecomendacoes(
                "Sugestões por BFS prof. 3", recB2);

        // Usuário fanático por fantasia (leu Hobbit, Nárnia, Silmarillion)
        List<Livro> leidosPorC = Arrays.asList(hobbit, narnia, silmarillion);
        System.out.println("\n  Usuário C leu: " + leidosPorC);

        List<Livro> recC1 = sistema.recomendarPorLeituras(leidosPorC, 2, 5);
        SistemaRecomendacao.exibirRecomendacoes(
                "Sugestões por leituras anteriores", recC1);

        List<Livro> recC2 = sistema.recomendarPorGenero(leidosPorC, 3);
        SistemaRecomendacao.exibirRecomendacoes(
                "Outros livros do gênero Fantasia", recC2);

        // VERIFICAÇÕES
        System.out.println("\n  ┌─ Verificações no grafo");
        System.out.printf("  │  Hobbit → Senhor dos Anéis ? %b%n",
                grafo.existeRelacao(hobbit, senhorAneis));
        System.out.printf("  │  Hobbit → Duna ?            %b%n",
                grafo.existeRelacao(hobbit, dunas));
        System.out.printf("  │  Total de livros no grafo:  %d%n",
                grafo.totalLivros());
        System.out.printf("  │  Total de relações no grafo: %d%n",
                grafo.totalRelacoes());
        System.out.println("  └─────────────────────────────────────────────────────");

        System.out.println("\n  Demonstração concluída com sucesso!");

        // SISTEMA DE RECOMENDAÇÃO
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       RECOMENDAÇÕES COM ALGORITMO DE DIJKSTRA            ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println("  Quanto menor a distância entre dois livros no grafo,");
        System.out.println("  maior a afinidade e a chance de ser uma boa recomendação.");

        sistema.exibirRecomendacoesDijkstra(hobbit, 8);
        sistema.exibirRecomendacoesDijkstra(fundacao, 8);
        sistema.exibirRecomendacoesDijkstra(crime, 8);

        List<Livro> recDijkstraDuna = sistema.recomendarPorDijkstra(dunas, 5);
        SistemaRecomendacao.exibirRecomendacoes(
                "Top 5 recomendações por Dijkstra a partir de \"Duna\"", recDijkstraDuna);
    }
}
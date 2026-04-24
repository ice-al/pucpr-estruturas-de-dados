// Somativa 2 Estrutura de Dados
// Alice Fernanda Soldi Nardelli

package sistema.recomendacao;

import java.util.Objects;

//Representa um livro no sistema de recomendação.
public class Livro {

    private String titulo;
    private String autor;
    private String genero;
    private int anoPub;

    public Livro(String titulo, String autor, String genero, int anoPub) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.anoPub = anoPub;
    }

    // Getters
    public String getTitulo()  { return titulo; }
    public String getAutor()   { return autor; }
    public String getGenero()  { return genero; }
    public int    getAnoPub()  { return anoPub; }

    //Dois livros são iguais se possuem o mesmo título e autor.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Livro)) return false;
        Livro outro = (Livro) obj;
        return Objects.equals(titulo, outro.titulo) &&
                Objects.equals(autor,  outro.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor);
    }

    @Override
    public String toString() {
        return String.format("\"%s\" - %s (%s, %d)", titulo, autor, genero, anoPub);
    }
}

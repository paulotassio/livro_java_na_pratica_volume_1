/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 1
 * No livro: arquivo Livro.java
 */
package questao1;

public class Livro {
    private final String titulo;
    private final String autor;
    private final int paginas;

    public Livro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public Livro(String titulo, String autor) {
        this(titulo, autor, 0);
    }

    @Override
    public String toString() {
        return titulo + ", de " + autor + (paginas > 0 ? " (" + paginas + " p.)" : "");
    }
}

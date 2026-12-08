/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.1 — Classes abstratas
 * No livro: arquivo Forma.java
 */
package exemplo01;

public abstract class Forma {
    private final String nome;

    protected Forma(String nome) {
        this.nome = nome;
    }

    public abstract double area();

    public abstract double perimetro();

    public String resumo() {
        return "%-10s área %7.2f   perímetro %6.2f".formatted(nome, area(), perimetro());
    }
}

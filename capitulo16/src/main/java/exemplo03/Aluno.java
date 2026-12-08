/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.3 — Interfaces do próprio Java: Comparable
 * No livro: arquivo Aluno.java
 */
package exemplo03;

public class Aluno implements Comparable<Aluno> {
    private final String nome;
    private final double media;

    public Aluno(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }

    @Override
    public int compareTo(Aluno outro) {
        return Double.compare(outro.media, this.media);   // maior média primeiro
    }

    @Override
    public String toString() {
        return "%s (%.1f)".formatted(nome, media);
    }
}

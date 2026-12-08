/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 5
 * No livro: arquivo Aluno.java
 */
package questao5;

public class Aluno {
    private static int contador = 0;

    private final int matricula;
    private final String nome;
    private final String curso;

    public Aluno(String nome, String curso) {
        contador++;
        this.matricula = 2026000 + contador;
        this.nome = nome;
        this.curso = curso;
    }

    public Aluno(String nome) {
        this(nome, "Não definido");
    }

    @Override
    public String toString() {
        return matricula + " — " + nome + " — " + curso;
    }
}

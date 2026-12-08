/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    Aluno criar(String nome, double n1, double n2, double n3) {
        Aluno a = new Aluno();
        a.nome = nome;
        a.nota1 = n1;
        a.nota2 = n2;
        a.nota3 = n3;
        return a;
    }

    void main() {
        Aluno[] alunos = {
            criar("Ana", 8, 7.5, 9),
            criar("Bruno", 5, 6, 6.5),
            criar("Carla", 3, 4.5, 5)
        };
        for (Aluno a : alunos) {
            IO.println("%-6s média %.2f — %s".formatted(a.nome, a.media(), a.situacao()));
        }
    }
}

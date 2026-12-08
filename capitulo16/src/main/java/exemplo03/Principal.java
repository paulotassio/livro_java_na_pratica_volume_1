/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.3 — Interfaces do próprio Java: Comparable
 * No livro: arquivo Principal.java
 */
package exemplo03;

import java.util.Arrays;

public class Principal {

    void main() {
        Aluno[] turma = {
            new Aluno("Bruno", 7.5),
            new Aluno("Ana", 9.2),
            new Aluno("Carla", 6.8),
            new Aluno("Davi", 8.4)
        };
        Arrays.sort(turma);
        IO.println(Arrays.toString(turma));
    }
}

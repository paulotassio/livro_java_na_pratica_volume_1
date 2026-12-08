/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    void main() {
        IO.println(new Aluno("Ana", "Sistemas de Informação"));
        IO.println(new Aluno("Bruno", "Engenharia de Computação"));
        IO.println(new Aluno("Carla"));
    }
}

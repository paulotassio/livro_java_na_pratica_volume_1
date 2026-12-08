/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        IO.println(new Livro("Iracema", "José de Alencar", 160));
        IO.println(new Livro("O Quinze", "Rachel de Queiroz"));
    }
}

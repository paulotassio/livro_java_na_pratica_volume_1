/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        IO.println(Validador.ehEmailValido("ana@exemplo.com"));
        IO.println(Validador.ehEmailValido("ana@exemplo"));
        IO.println(Validador.ehEmailValido("@exemplo.com"));
        IO.println(Validador.ehSenhaForte("Java2026"));
        IO.println(Validador.ehSenhaForte("java2026"));
        IO.println(Validador.ehSenhaForte("Jv26"));
    }
}

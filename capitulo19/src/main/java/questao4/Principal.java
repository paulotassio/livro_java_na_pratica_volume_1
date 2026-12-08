/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 * Valores digitados no exemplo do livro: java | javanapratica | Javanapratica | Javanapratica25
 */
package questao4;

public class Principal {

    void main() {
        while (true) {
            try {
                new Senha(IO.readln("Crie uma senha: "));
                IO.println("Senha aceita.");
                break;
            } catch (IllegalArgumentException e) {
                IO.println(e.getMessage());
            }
        }
    }
}

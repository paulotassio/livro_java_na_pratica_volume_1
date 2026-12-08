/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Retangulo r = new Retangulo(3, 4);
        IO.println("Área: " + r.area());
        try {
            Retangulo invalido = new Retangulo(5, -1);
            IO.println("Área: " + invalido.area());
        } catch (IllegalArgumentException e) {
            IO.println("Não foi possível criar: " + e.getMessage());
        }
    }
}

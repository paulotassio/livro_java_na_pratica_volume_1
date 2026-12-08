/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Forma[] formas = { new Circulo(2), new Retangulo(3, 4), new Triangulo(6, 5) };
        double soma = 0;
        for (Forma f : formas) {
            IO.println("%-10s %.2f".formatted(f.getClass().getSimpleName(), f.area()));
            soma += f.area();
        }
        IO.println("Soma das áreas: %.2f".formatted(soma));
    }
}

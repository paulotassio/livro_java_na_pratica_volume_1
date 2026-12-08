/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    String descrever(Object forma) {
        return switch (forma) {
            case Circulo(double r) -> "círculo de raio %.1f".formatted(r);
            case Retangulo(double l, double a) when l == a -> "quadrado de lado %.1f".formatted(l);
            case Retangulo(double l, double a) -> "retângulo %.1f x %.1f".formatted(l, a);
            case Triangulo(double b, double a) -> "triângulo de base %.1f".formatted(b);
            default -> "forma desconhecida";
        };
    }

    void main() {
        Object[] formas = { new Circulo(2), new Retangulo(3, 3), new Retangulo(2, 5), new Triangulo(4, 1) };
        for (Object f : formas) {
            IO.println(descrever(f));
        }
    }
}

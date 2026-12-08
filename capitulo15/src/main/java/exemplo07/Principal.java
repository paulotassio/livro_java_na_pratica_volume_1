/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.5 — Padrões de record
 * No livro: arquivo Principal.java
 */
package exemplo07;

public class Principal {

    double area(Object forma) {
        return switch (forma) {
            case Circulo(double r) -> Math.PI * r * r;
            case Retangulo(double l, double a) when l == a -> l * l;
            case Retangulo(double l, double a) -> l * a;
            default -> 0;
        };
    }

    void main() {
        Object[] formas = { new Circulo(1), new Retangulo(2, 3), new Retangulo(4, 4), "texto" };
        for (Object f : formas) {
            IO.println("%-30s área = %.2f".formatted(f, area(f)));
        }
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.1 — Classes abstratas
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Forma[] formas = { new Circulo(1.5), new Retangulo(3, 4) };
        double total = 0;
        for (Forma f : formas) {
            IO.println(f.resumo());
            total += f.area();
        }
        IO.println("Área total: %.2f".formatted(total));
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.5 — Membros estáticos
 * No livro: arquivo Principal.java
 * Valores digitados no exemplo do livro: 30 | 42,195
 */
package exemplo06;

public class Principal {

    void main() {
        double c = Conversor.lerDouble("Temperatura em °C: ");
        IO.println("%.1f °F".formatted(Conversor.celsiusParaFahrenheit(c)));
        double km = Conversor.lerDouble("Distância em km: ");
        IO.println("%.2f milhas".formatted(Conversor.kmParaMilhas(km)));
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 * Valores digitados no exemplo do livro: 70
 */
package questao3;

public class Principal {

    void main() {
        double peso = Double.parseDouble(IO.readln("Seu peso na Terra (kg): ").replace(",", "."));
        for (Planeta p : Planeta.values()) {
            IO.println("%-9s %6.1f kg".formatted(p.getNome(), p.pesoEquivalente(peso)));
        }
    }
}

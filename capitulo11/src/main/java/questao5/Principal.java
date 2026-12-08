/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    void main() {
        Cofrinho c = new Cofrinho();
        int[] depositos = {25, 50, 100, 3, 10, 25};
        for (int d : depositos) {
            if (!c.depositar(d)) {
                IO.println("Moeda de " + d + " centavos não existe.");
            }
        }
        IO.println("Moedas: " + c.getQuantidadeMoedas());
        IO.println("Total: R$ %.2f".formatted(c.getTotal()));
    }
}

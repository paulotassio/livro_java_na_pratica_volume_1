/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Funcionario[] folha = {
            new Gerente("Bruno", 6000),
            new Vendedor("Carla", 2000, 40000),
            new Estagiario("Davi", 1200)
        };
        double total = 0;
        for (Funcionario f : folha) {
            IO.println("%-6s R$ %,10.2f".formatted(f.getNome(), f.salarioFinal()));
            total += f.salarioFinal();
        }
        IO.println("%-6s R$ %,10.2f".formatted("TOTAL", total));
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Funcionario[] equipe = {
            new Funcionario("Ana", 3000),
            new Gerente("Bruno", 6000),
            new Vendedor("Carla", 2000, 40000)
        };
        for (Funcionario f : equipe) {
            IO.println("%-6s R$ %,.2f".formatted(f.getNome(), f.salarioFinal()));
        }
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        IO.println(new Carro("QEA1B23", "Onix", 2024, 4).descricao());
        IO.println(new Moto("OTZ9C87", "CG 160", 2025, 160).descricao());
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        IO.println(new Endereco("Rua A", 123, "Belém", "pa").formatado());
        IO.println(new Endereco("Travessa B", -5, "Marabá", "Pa").formatado());
    }
}

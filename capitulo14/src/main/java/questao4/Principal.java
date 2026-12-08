/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        ContaBancaria[] contas = { new ContaBancaria(1, "Ana"), new ContaEspecial(2, "Bruno", 500) };
        for (ContaBancaria c : contas) {
            c.depositar(200);
            boolean ok = c.sacar(450);
            IO.println(c.resumo() + (ok ? "" : " — saque de 450 recusado"));
        }
    }
}

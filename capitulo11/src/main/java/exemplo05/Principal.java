/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.5 — Membros estáticos
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() {
        Conta a = new Conta();
        a.abrir("Ana");
        a.depositar(1000);
        Conta b = new Conta();
        b.abrir("Bruno");
        b.depositar(500);

        Conta.setTaxaJurosMensal(0.01);
        a.renderJuros();
        b.renderJuros();

        IO.println(a.resumo());
        IO.println(b.resumo());
        IO.println("Contas abertas: " + Conta.getTotalDeContas());
    }
}

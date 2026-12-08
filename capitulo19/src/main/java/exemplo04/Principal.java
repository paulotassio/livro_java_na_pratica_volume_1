/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.4 — Criando as suas próprias exceções
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        Conta ana = new Conta("Ana");
        Conta bruno = new Conta("Bruno");
        ana.depositar(500);

        double[] transferencias = {200, 450, -10};
        for (double valor : transferencias) {
            try {
                ana.transferir(valor, bruno);
                IO.println("Transferência de R$ %.2f realizada.".formatted(valor));
            } catch (SaldoInsuficienteException e) {
                IO.println(e.getMessage());
                IO.println("Faltam R$ %.2f.".formatted(e.getFalta()));
            } catch (IllegalArgumentException e) {
                IO.println("Valor inválido: " + e.getMessage());
            }
        }
        IO.println(ana);
        IO.println(bruno);
    }
}

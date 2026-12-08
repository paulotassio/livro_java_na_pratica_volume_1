/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.4 — Acoplamento fraco
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        Loja lojaA = new Loja(new NotificadorEmail());
        Loja lojaB = new Loja(new NotificadorSms());
        lojaA.despacharPedido(1001, "ana@exemplo.com");
        lojaB.despacharPedido(1002, "(91) 98888-0000");
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.4 — Acoplamento fraco
 * No livro: arquivo Loja.java
 */
package exemplo04;

public class Loja {
    private final Notificador notificador;

    public Loja(Notificador notificador) {
        this.notificador = notificador;
    }

    public void despacharPedido(int numero, String cliente) {
        // ... aqui ficaria a lógica de envio do pedido ...
        notificador.enviar(cliente, "Seu pedido " + numero + " foi enviado e chega em até 5 dias úteis.");
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.6 — Enumerações e switch
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    String mensagem(StatusPedido status) {
        return switch (status) {
            case AGUARDANDO_PAGAMENTO -> "Aguardando a confirmação do pagamento.";
            case PAGO -> "Pagamento aprovado. Seu pedido está sendo separado.";
            case ENVIADO -> "Seu pedido está a caminho!";
            case ENTREGUE -> "Pedido entregue. Obrigado!";
            case CANCELADO -> "Pedido cancelado.";
        };
    }

    void main() {
        for (StatusPedido s : StatusPedido.values()) {
            IO.println(s + ": " + mensagem(s));
        }
    }
}

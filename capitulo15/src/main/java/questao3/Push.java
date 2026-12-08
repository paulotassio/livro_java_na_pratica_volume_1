/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 3
 * No livro: arquivo Push.java
 */
package questao3;

public class Push extends Notificacao {

    public Push(String destinatario, String mensagem) {
        super(destinatario, mensagem);
    }

    @Override
    public void enviar() {
        IO.println("[Push] " + getMensagem() + " (app de " + getDestinatario() + ")");
    }
}

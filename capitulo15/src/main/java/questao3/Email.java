/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 3
 * No livro: arquivo Email.java
 */
package questao3;

public class Email extends Notificacao {

    public Email(String destinatario, String mensagem) {
        super(destinatario, mensagem);
    }

    @Override
    public void enviar() {
        IO.println("[E-mail] Para: " + getDestinatario() + " | " + getMensagem());
    }
}

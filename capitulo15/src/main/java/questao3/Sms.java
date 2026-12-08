/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 3
 * No livro: arquivo Sms.java
 */
package questao3;

public class Sms extends Notificacao {

    public Sms(String destinatario, String mensagem) {
        super(destinatario, mensagem);
    }

    @Override
    public void enviar() {
        String texto = getMensagem();
        if (texto.length() > 160) {
            texto = texto.substring(0, 160);
        }
        IO.println("[SMS] " + getDestinatario() + ": " + texto);
    }
}

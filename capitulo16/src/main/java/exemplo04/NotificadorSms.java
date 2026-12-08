/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.4 — Acoplamento fraco
 * No livro: arquivo NotificadorSms.java
 */
package exemplo04;

public class NotificadorSms implements Notificador {

    @Override
    public void enviar(String destinatario, String mensagem) {
        String curta = mensagem.length() > 40 ? mensagem.substring(0, 40) + "…" : mensagem;
        IO.println("[SMS para " + destinatario + "] " + curta);
    }
}

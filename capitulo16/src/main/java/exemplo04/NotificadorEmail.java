/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.4 — Acoplamento fraco
 * No livro: arquivo NotificadorEmail.java
 */
package exemplo04;

public class NotificadorEmail implements Notificador {

    @Override
    public void enviar(String destinatario, String mensagem) {
        IO.println("[e-mail para " + destinatario + "] " + mensagem);
    }
}

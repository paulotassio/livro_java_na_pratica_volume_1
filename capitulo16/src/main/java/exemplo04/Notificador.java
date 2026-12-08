/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.4 — Acoplamento fraco
 * No livro: arquivo Notificador.java
 */
package exemplo04;

public interface Notificador {
    void enviar(String destinatario, String mensagem);
}

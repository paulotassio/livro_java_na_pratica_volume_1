/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.6 — Encadeando exceções
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() {
        try {
            Configuracao.carregar("sistema.conf");
        } catch (ConfiguracaoException e) {
            IO.println(e.getMessage());
            IO.println("Causa: " + e.getCause().getClass().getSimpleName());
        }
    }
}

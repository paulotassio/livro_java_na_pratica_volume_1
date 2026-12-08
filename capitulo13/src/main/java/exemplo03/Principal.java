/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.4 — Enumerações
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        DiaSemana hoje = DiaSemana.TERCA;
        IO.println(hoje);
        IO.println(hoje.ordinal());
        IO.println(hoje == DiaSemana.TERCA);

        for (DiaSemana d : DiaSemana.values()) {
            IO.print(d + " ");
        }
        IO.println();

        DiaSemana lido = DiaSemana.valueOf("SABADO");
        IO.println(lido);
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.2 — Um exemplo com robôs
 * No livro: arquivo RoboExplorador.java
 */
package exemplo01;

import java.time.LocalDate;

public class RoboExplorador extends Robo {
    private final int autonomiaHoras;

    public RoboExplorador(String nome, String numeroSerie, LocalDate dataFabricacao,
                          String fabricante, int autonomiaHoras) {
        super(nome, numeroSerie, dataFabricacao, fabricante);
        this.autonomiaHoras = autonomiaHoras;
    }

    public void explorar(String local) {
        IO.println(getNome() + " partiu para explorar " + local
                + " com " + autonomiaHoras + " horas de autonomia.");
    }
}

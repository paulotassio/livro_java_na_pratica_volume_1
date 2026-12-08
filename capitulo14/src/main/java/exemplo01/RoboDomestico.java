/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.2 — Um exemplo com robôs
 * No livro: arquivo RoboDomestico.java
 */
package exemplo01;

import java.time.LocalDate;

public class RoboDomestico extends Robo {
    private final String tarefaPrincipal;

    public RoboDomestico(String nome, String numeroSerie, LocalDate dataFabricacao,
                         String fabricante, String tarefaPrincipal) {
        super(nome, numeroSerie, dataFabricacao, fabricante);
        this.tarefaPrincipal = tarefaPrincipal;
    }

    public void trabalhar() {
        IO.println(getNome() + " está realizando: " + tarefaPrincipal);
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.2 — Um exemplo com robôs
 * No livro: arquivo Principal.java
 */
package exemplo01;

import java.time.LocalDate;

public class Principal {

    void main() {
        RoboDomestico lumi = new RoboDomestico("Lumi", "D-102",
                LocalDate.of(2026, 3, 15), "Lar Robótica", "limpeza da casa");
        RoboExplorador faisca = new RoboExplorador("Faísca", "E-007",
                LocalDate.of(2025, 11, 2), "Andes Tecnologia", 36);

        IO.println("=== ROBÔ DOMÉSTICO ===");
        lumi.exibirInformacoes();
        lumi.trabalhar();

        IO.println();
        IO.println("=== ROBÔ EXPLORADOR ===");
        faisca.exibirInformacoes();
        faisca.explorar("a caverna de Maquiné");
    }
}

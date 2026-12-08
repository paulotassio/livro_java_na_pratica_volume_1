/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.2 — Um exemplo com robôs
 * No livro: arquivo Robo.java
 */
package exemplo01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Robo {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final String nome;
    private final String numeroSerie;
    private final LocalDate dataFabricacao;
    private final String fabricante;

    public Robo(String nome, String numeroSerie, LocalDate dataFabricacao, String fabricante) {
        this.nome = nome;
        this.numeroSerie = numeroSerie;
        this.dataFabricacao = dataFabricacao;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return nome;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void exibirInformacoes() {
        IO.println("Nome: " + nome);
        IO.println("Número de série: " + numeroSerie);
        IO.println("Data de fabricação: " + dataFabricacao.format(FORMATO));
        IO.println("Fabricante: " + fabricante);
    }
}

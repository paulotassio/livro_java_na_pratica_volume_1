/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 1
 * No livro: arquivo Veiculo.java
 */
package questao1;

public class Veiculo {
    private final String placa;
    private final String modelo;
    private final int ano;

    public Veiculo(String placa, String modelo, int ano) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String descricao() {
        return modelo + " " + ano + " (" + placa + ")";
    }
}

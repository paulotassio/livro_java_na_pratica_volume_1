/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 1
 * No livro: arquivo Carro.java
 */
package questao1;

public class Carro extends Veiculo {
    private final int portas;

    public Carro(String placa, String modelo, int ano, int portas) {
        super(placa, modelo, ano);
        this.portas = portas;
    }

    @Override
    public String descricao() {
        return super.descricao() + ", " + portas + " portas";
    }
}

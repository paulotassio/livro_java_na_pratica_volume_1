/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    double pedagio(Veiculo v) {
        return switch (v) {
            case Moto m -> 4.50;
            case Carro c -> 9.00;
            case Caminhao(String placa, int eixos, double toneladas) when toneladas > 20 -> eixos * 9.00 + 10;
            case Caminhao(String placa, int eixos, double toneladas) -> eixos * 9.00;
        };
    }

    void main() {
        Veiculo[] fila = { new Moto("ABC1D23"), new Carro("EFG4H56", 2), new Caminhao("IJK7L89", 5, 32) };
        for (Veiculo v : fila) {
            IO.println("%-45s R$ %6.2f".formatted(v, pedagio(v)));
        }
    }
}

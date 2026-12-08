/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.2 — Interfaces
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
public interface Tributavel {

    double calcularImposto();

    String identificacao();

    default String linhaDeRelatorio() {
        return "%-28s R$ %7.2f".formatted(identificacao(), calcularImposto());
    }

    static double somarImpostos(Tributavel[] itens) {
        double total = 0;
        for (Tributavel t : itens) {
            total += t.calcularImposto();
        }
        return total;
    }
}

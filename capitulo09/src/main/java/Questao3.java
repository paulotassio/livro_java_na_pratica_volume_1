/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Gabarito — Questão 3
 */
void main() {
    String[] dias = {"dom", "seg", "ter", "qua", "qui", "sex", "sáb"};
    double[] vendas = {320.0, 650.0, 480.0, 910.0, 1240.0, 1580.0, 990.0};
    for (int i = 0; i < dias.length; i++) {
        int asteriscos = (int) (vendas[i] / 100);
        IO.println("%s | %-16s %.1f".formatted(dias[i], "*".repeat(asteriscos), vendas[i]));
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.8 — Documentando métodos
 */
/**
 * Calcula o valor de uma prestação pelo sistema de juros compostos.
 *
 * @param valor  valor financiado
 * @param taxa   taxa de juros mensal (0.02 significa 2%)
 * @param meses  número de prestações
 * @return o valor de cada prestação
 */
double calcularPrestacao(double valor, double taxa, int meses) {
    return valor * taxa / (1 - Math.pow(1 + taxa, -meses));
}

void main() {
    IO.println("Prestação: R$ %.2f".formatted(calcularPrestacao(10000, 0.02, 12)));
}

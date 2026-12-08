/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.3 — Constantes
 */
void main() {
    final double NOTA_MINIMA = 6.0;
    final int MESES_NO_ANO = 12;

    double salarioMensal = 2500.0;
    IO.println("Salário anual: " + salarioMensal * MESES_NO_ANO);
    IO.println("Nota mínima: " + NOTA_MINIMA);
}

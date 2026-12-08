/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.3 — Retornando um valor
 */
double calcularMedia(double nota1, double nota2) {
    return (nota1 + nota2) / 2;
}

void main() {
    double media = calcularMedia(7.5, 9.0);
    IO.println("Média: " + media);
    IO.println("Outra média: " + calcularMedia(5, 6));
}

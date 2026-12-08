/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Gabarito — Questão 4
 */
void main() {
    int nota1 = 7;
    int nota2 = 8;
    double media1 = (nota1 + nota2) / 2.0;          // dividindo por um double
    double media2 = (double) (nota1 + nota2) / 2;   // convertendo a soma com cast
    IO.println(media1);
    IO.println(media2);
}

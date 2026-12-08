/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.7 — Conversão de tipos
 */
void main() {
    int inteiro = 10;
    double real = inteiro;      // conversão automática
    IO.println(real);
    IO.println(inteiro + 2.5);  // o int vira double para a conta
}

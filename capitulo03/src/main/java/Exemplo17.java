/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.7 — Conversão de tipos
 */
void main() {
    double preco = 19.99;
    int precoInteiro = (int) preco;
    IO.println(precoInteiro);

    int a = 7;
    int b = 2;
    double divisao = (double) a / b;
    IO.println(divisao);
}

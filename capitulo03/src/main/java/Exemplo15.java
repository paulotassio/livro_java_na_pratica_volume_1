/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.6 — Operadores relacionais e lógicos
 */
void main() {
    int idade = 25;
    double renda = 1800.0;
    boolean temCadastro = false;

    IO.println(idade >= 18);
    IO.println(idade >= 18 && renda >= 2000);
    IO.println(idade >= 18 || renda >= 2000);
    IO.println(!temCadastro);
}

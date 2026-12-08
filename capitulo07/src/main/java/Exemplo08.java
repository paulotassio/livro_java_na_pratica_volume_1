/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.5 — Escopo das variáveis
 */
void tentarZerar(int valor) {
    valor = 0;
    IO.println("Dentro do método: " + valor);
}

void main() {
    int saldo = 500;
    tentarZerar(saldo);
    IO.println("No main: " + saldo);
}

/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.5 — Escopo das variáveis
 */
int dobrar(int numero) {
    int resultado = numero * 2;
    return resultado;
}

void main() {
    int numero = 10;
    int resultado = dobrar(numero);
    IO.println(numero + " dobrado é " + resultado);
}

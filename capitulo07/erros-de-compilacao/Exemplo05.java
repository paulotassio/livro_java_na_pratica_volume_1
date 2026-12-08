/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.3 — Retornando um valor
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
String sinal(int n) {
    if (n > 0) {
        return "positivo";
    } else if (n < 0) {
        return "negativo";
    }
}

void main() {
    IO.println(sinal(5));
}

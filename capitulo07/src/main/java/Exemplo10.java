/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.7 — Recursão
 */
long fatorial(int n) {
    if (n <= 1) {
        return 1;               // caso base: encerra a recursão
    }
    return n * fatorial(n - 1); // caso recursivo
}

void main() {
    for (int i = 1; i <= 6; i++) {
        IO.println(i + "! = " + fatorial(i));
    }
}

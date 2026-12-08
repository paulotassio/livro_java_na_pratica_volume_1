/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.6 — Métodos que chamam métodos
 */
boolean ehPrimo(int n) {
    if (n < 2) {
        return false;
    }
    for (int divisor = 2; divisor * divisor <= n; divisor++) {
        if (n % divisor == 0) {
            return false;
        }
    }
    return true;
}

void mostrarPrimosAte(int limite) {
    for (int i = 2; i <= limite; i++) {
        if (ehPrimo(i)) {
            IO.print(i + " ");
        }
    }
    IO.println();
}

void main() {
    mostrarPrimosAte(50);
}

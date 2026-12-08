/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Gabarito — Questão 5
 */
int somarDigitos(int n) {
    if (n < 10) {
        return n;
    }
    return n % 10 + somarDigitos(n / 10);
}

void main() {
    IO.println(somarDigitos(1234));
    IO.println(somarDigitos(9));
    IO.println(somarDigitos(2026));
}

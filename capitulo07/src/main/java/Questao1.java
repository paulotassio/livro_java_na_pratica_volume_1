/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Gabarito — Questão 1
 */
double celsiusParaFahrenheit(double celsius) {
    return celsius * 9 / 5 + 32;
}

void main() {
    for (int c = 0; c <= 100; c += 10) {
        IO.println("%3d °C = %5.1f °F".formatted(c, celsiusParaFahrenheit(c)));
    }
}

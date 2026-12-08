/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: 36,5
 */
void main() {
    double celsius = Double.parseDouble(IO.readln("Temperatura (°C): ").replace(",", "."));
    double fahrenheit = celsius * 9 / 5 + 32;
    double kelvin = celsius + 273.15;
    IO.println("%.1f °F".formatted(fahrenheit));
    IO.println("%.1f K".formatted(kelvin));
}

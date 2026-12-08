/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.4 — O laço do-while
 * Valores digitados no exemplo do livro: 12 | -1 | 8,5
 */
void main() {
    double nota;
    do {
        nota = Double.parseDouble(IO.readln("Nota (0 a 10): ").replace(",", "."));
        if (nota < 0 || nota > 10) {
            IO.println("Nota inválida, tente de novo.");
        }
    } while (nota < 0 || nota > 10);
    IO.println("Nota registrada: " + nota);
}

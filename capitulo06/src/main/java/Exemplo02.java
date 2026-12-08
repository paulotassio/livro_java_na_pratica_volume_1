/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.2 — Contadores e acumuladores
 * Valores digitados no exemplo do livro: 8 | 6,5 | 9 | 7,5
 */
void main() {
    double soma = 0;        // acumulador
    int contador = 1;       // contador
    while (contador <= 4) {
        double nota = Double.parseDouble(IO.readln("Nota " + contador + ": ").replace(",", "."));
        soma += nota;
        contador++;
    }
    IO.println("Média: %.2f".formatted(soma / 4));
}

/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: 4 | 7 | 10 | 3 | 8 | 15 | 2 | 9 | 6 | 1
 */
void main() {
    int[] numeros = new int[10];
    for (int i = 0; i < numeros.length; i++) {
        numeros[i] = Integer.parseInt(IO.readln("Número " + (i + 1) + ": "));
    }

    IO.print("Ordem inversa:");
    for (int i = numeros.length - 1; i >= 0; i--) {
        IO.print(" " + numeros[i]);
    }
    IO.println();

    int somaPares = 0;
    int impares = 0;
    for (int n : numeros) {
        if (n % 2 == 0) {
            somaPares += n;
        } else {
            impares++;
        }
    }
    IO.println("Soma dos pares: " + somaPares);
    IO.println("Quantidade de ímpares: " + impares);
}

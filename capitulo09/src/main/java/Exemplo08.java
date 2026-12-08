/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.4 — A classe Arrays
 */
void main() {
    int[] numeros = {42, 7, 19, 3, 88, 25};
    Arrays.sort(numeros);
    IO.println(Arrays.toString(numeros));

    String[] nomes = {"Paulo", "Ana", "Theo", "Elaine"};
    Arrays.sort(nomes);
    IO.println(Arrays.toString(nomes));

    int[] maior = Arrays.copyOf(numeros, 8);
    IO.println(Arrays.toString(maior));

    double[] zeros = new double[3];
    Arrays.fill(zeros, 1.5);
    IO.println(Arrays.toString(zeros));
}

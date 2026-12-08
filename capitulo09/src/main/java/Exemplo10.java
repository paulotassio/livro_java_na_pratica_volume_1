/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.5 — Vetores são referências
 */
void dobrarTodos(int[] valores) {
    for (int i = 0; i < valores.length; i++) {
        valores[i] *= 2;
    }
}

double media(double[] valores) {
    double soma = 0;
    for (double v : valores) {
        soma += v;
    }
    return soma / valores.length;
}

void main() {
    int[] numeros = {5, 10, 15};
    dobrarTodos(numeros);
    IO.println(Arrays.toString(numeros));

    double[] temperaturas = {28.5, 31.0, 29.5, 30.0};
    IO.println("Temperatura média: " + media(temperaturas));
}

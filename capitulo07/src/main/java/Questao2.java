/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: 13 | 12 | 0 | 25
 */
int lerInteiro(String mensagem, int minimo, int maximo) {
    int valor;
    do {
        valor = Integer.parseInt(IO.readln(mensagem));
        if (valor < minimo || valor > maximo) {
            IO.println("Digite um valor entre " + minimo + " e " + maximo + ".");
        }
    } while (valor < minimo || valor > maximo);
    return valor;
}

void main() {
    int mes = lerInteiro("Mês: ", 1, 12);
    int dia = lerInteiro("Dia: ", 1, 31);
    IO.println("Data: %02d/%02d".formatted(dia, mes));
}

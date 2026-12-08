/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.5 — Condições compostas e decisões aninhadas
 * Valores digitados no exemplo do livro: 6,8 | 80
 */
void main() {
    double nota = Double.parseDouble(IO.readln("Nota: ").replace(",", "."));
    int frequencia = Integer.parseInt(IO.readln("Frequência (%): "));

    if (nota >= 6 && frequencia >= 75) {
        IO.println("Aprovado.");
    } else if (nota >= 4 && frequencia >= 75) {
        IO.println("Em recuperação.");
    } else {
        IO.println("Reprovado.");
    }
}

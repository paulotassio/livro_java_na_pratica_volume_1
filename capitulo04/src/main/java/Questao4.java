/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: Arroz | 27,90 | Feijão | 8,49 | Café | 18,50
 */
void main() {
    String p1 = IO.readln("Produto 1: ");
    double v1 = Double.parseDouble(IO.readln("Preço 1: ").replace(",", "."));
    String p2 = IO.readln("Produto 2: ");
    double v2 = Double.parseDouble(IO.readln("Preço 2: ").replace(",", "."));
    String p3 = IO.readln("Produto 3: ");
    double v3 = Double.parseDouble(IO.readln("Preço 3: ").replace(",", "."));

    IO.println();
    IO.println("%-15s%10.2f".formatted(p1, v1));
    IO.println("%-15s%10.2f".formatted(p2, v2));
    IO.println("%-15s%10.2f".formatted(p3, v3));
    IO.println("%-15s%10.2f".formatted("TOTAL", v1 + v2 + v3));
}

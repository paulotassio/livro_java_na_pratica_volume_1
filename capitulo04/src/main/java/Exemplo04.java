/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.2 — Lendo dados com IO.readln
 * Valores digitados no exemplo do livro: 1,75
 */
void main() {
    String texto = IO.readln("Altura: ");
    double altura = Double.parseDouble(texto.replace(",", "."));
    IO.println("Altura informada: " + altura);
}

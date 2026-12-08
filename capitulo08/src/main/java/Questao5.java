/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: Programar em Java exige prática diária
 */
void main() {
    String[] palavras = IO.readln("Frase: ").strip().split(" ");
    String maisLonga = "";
    for (String p : palavras) {
        IO.println("%-12s %d".formatted(p, p.length()));
        if (p.length() > maisLonga.length()) {
            maisLonga = p;
        }
    }
    IO.println("Palavra mais longa: " + maisLonga);
}

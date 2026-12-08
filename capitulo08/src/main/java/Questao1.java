/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: Java é uma linguagem orientada a objetos
 */
void main() {
    String frase = IO.readln("Frase: ");
    String minusculas = frase.toLowerCase();
    int vogais = 0;
    for (int i = 0; i < minusculas.length(); i++) {
        char c = minusculas.charAt(i);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            vogais++;
        }
    }
    IO.println("Caracteres: " + frase.length());
    IO.println("Vogais (sem acento): " + vogais);
    IO.println(frase.toUpperCase());
}

/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.1 — Textos são sequências de caracteres
 */
void main() {
    String palavra = "Belém";
    for (int i = 0; i < palavra.length(); i++) {
        IO.println(i + ": " + palavra.charAt(i));
    }
}

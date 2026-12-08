/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.1 — Textos são sequências de caracteres
 */
void main() {
    String titulo = "Java na prática";
    IO.println("Tamanho: " + titulo.length());
    IO.println("Primeiro caractere: " + titulo.charAt(0));
    IO.println("Último caractere: " + titulo.charAt(titulo.length() - 1));
}

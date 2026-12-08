/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.7 — Montando textos com StringBuilder
 */
boolean ehPalindromo(String texto) {
    String limpo = texto.replace(" ", "").toLowerCase();
    String invertido = new StringBuilder(limpo).reverse().toString();
    return limpo.equals(invertido);
}

void main() {
    IO.println(ehPalindromo("Arara"));
    IO.println(ehPalindromo("Socorram me subi no onibus em Marrocos"));
    IO.println(ehPalindromo("Java"));
}

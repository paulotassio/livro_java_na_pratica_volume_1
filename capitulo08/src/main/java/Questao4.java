/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Gabarito — Questão 4
 */
String censurar(String texto, String palavra) {
    String textoMinusculo = texto.toLowerCase();
    String palavraMinuscula = palavra.toLowerCase();
    StringBuilder sb = new StringBuilder(texto);
    int posicao = textoMinusculo.indexOf(palavraMinuscula);
    while (posicao != -1) {
        for (int i = posicao; i < posicao + palavra.length(); i++) {
            sb.setCharAt(i, '*');
        }
        posicao = textoMinusculo.indexOf(palavraMinuscula, posicao + palavra.length());
    }
    return sb.toString();
}

void main() {
    IO.println(censurar("Que droga! Esta DROGA de impressora travou.", "droga"));
}

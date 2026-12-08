/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.4 — Transformando textos
 */
void main() {
    String cidade = "belém";
    cidade.toUpperCase();
    IO.println(cidade);

    cidade = cidade.toUpperCase();
    IO.println(cidade);
}

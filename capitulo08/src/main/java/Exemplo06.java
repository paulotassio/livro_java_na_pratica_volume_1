/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.4 — Transformando textos
 */
void main() {
    String nome = "   Paulo Tássio   ";
    IO.println("[" + nome + "]");
    IO.println("[" + nome.strip() + "]");
    IO.println(nome.strip().toUpperCase());
    IO.println(nome.strip().toLowerCase());
    IO.println("2026-12-08".replace("-", "/"));
    IO.println("=".repeat(20));
}

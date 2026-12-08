/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.2 — Pesquisando dentro de um texto
 */
void main() {
    String email = "maria.souza@empresa.com.br";
    IO.println(email.contains("@"));
    IO.println(email.endsWith(".br"));
    IO.println(email.startsWith("joao"));
    IO.println(email.indexOf("@"));
    IO.println(email.indexOf("x"));
    IO.println(email.lastIndexOf("."));
}

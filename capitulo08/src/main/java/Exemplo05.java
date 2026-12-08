/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.3 — Recortando textos
 */
void main() {
    String linha = "Ana;32;Fortaleza;CE";
    String[] partes = linha.split(";");
    IO.println("Nome: " + partes[0]);
    IO.println("Idade: " + partes[1]);
    IO.println("Cidade: " + partes[2] + "/" + partes[3]);
    IO.println("Quantidade de partes: " + partes.length);
}

/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.3 — Recortando textos
 */
void main() {
    String email = "maria.souza@empresa.com.br";
    int arroba = email.indexOf("@");

    String usuario = email.substring(0, arroba);
    String dominio = email.substring(arroba + 1);

    IO.println("Usuário: " + usuario);
    IO.println("Domínio: " + dominio);
}

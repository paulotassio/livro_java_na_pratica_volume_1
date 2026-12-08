/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.4 — Comparando textos
 * Valores digitados no exemplo do livro: aluno | 123
 */
void main() {
    String usuario = IO.readln("Usuário: ");
    String senha = IO.readln("Senha: ");
    if (usuario.equals("aluno") && senha.equals("123")) {
        IO.println("Acesso liberado.");
    } else {
        IO.println("Usuário ou senha incorretos.");
    }
}

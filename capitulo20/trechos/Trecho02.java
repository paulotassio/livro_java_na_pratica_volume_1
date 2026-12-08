/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.7 — Corrigindo um cadastro em arquivo
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
public String salvar() {
    try {
        FileWriter file = new FileWriter("usuarios cadastrados.txt", true);
        PrintWriter pw = new PrintWriter(file);
        pw.println("nome: " + this.nome);
        pw.println("senha: " + this.senha);
        pw.close();
    } catch (Exception e) {
        System.out.println("erro: " + e);
    }
    return "dados salvos com sucesso!";
}

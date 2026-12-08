/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: joao@empresa
 */
void main() {
    String email = IO.readln("E-mail: ").strip();
    int arroba = email.indexOf("@");
    if (arroba == -1 || arroba != email.lastIndexOf("@")) {
        IO.println("Inválido: o e-mail deve ter exatamente um @.");
    } else if (arroba == 0) {
        IO.println("Inválido: falta o usuário antes do @.");
    } else if (!email.substring(arroba + 1).contains(".")) {
        IO.println("Inválido: falta um ponto no domínio.");
    } else {
        IO.println("E-mail válido.");
    }
}

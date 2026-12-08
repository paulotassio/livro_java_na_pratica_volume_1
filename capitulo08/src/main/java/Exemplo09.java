/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.6 — Caracteres
 */
void main() {
    String senha = "Java2026!";
    int letras = 0, digitos = 0, maiusculas = 0, outros = 0;
    for (int i = 0; i < senha.length(); i++) {
        char c = senha.charAt(i);
        if (Character.isLetter(c)) {
            letras++;
            if (Character.isUpperCase(c)) {
                maiusculas++;
            }
        } else if (Character.isDigit(c)) {
            digitos++;
        } else {
            outros++;
        }
    }
    IO.println("Letras: %d (maiúsculas: %d), dígitos: %d, outros: %d"
            .formatted(letras, maiusculas, digitos, outros));
}

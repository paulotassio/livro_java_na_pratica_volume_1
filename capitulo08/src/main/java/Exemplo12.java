/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.8 — Exemplo completo: formatando um CPF
 * Valores digitados no exemplo do livro: 123.456.78909
 */
String somenteDigitos(String texto) {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < texto.length(); i++) {
        char c = texto.charAt(i);
        if (Character.isDigit(c)) {
            sb.append(c);
        }
    }
    return sb.toString();
}

String formatarCpf(String digitos) {
    return digitos.substring(0, 3) + "." + digitos.substring(3, 6) + "."
            + digitos.substring(6, 9) + "-" + digitos.substring(9);
}

void main() {
    String digitado = IO.readln("CPF: ");
    String digitos = somenteDigitos(digitado);
    if (digitos.length() != 11) {
        IO.println("Um CPF tem 11 dígitos; você digitou " + digitos.length() + ".");
    } else {
        IO.println("CPF formatado: " + formatarCpf(digitos));
    }
}

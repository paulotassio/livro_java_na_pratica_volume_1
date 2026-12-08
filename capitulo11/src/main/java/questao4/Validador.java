/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 4
 * No livro: arquivo Validador.java
 */
package questao4;

public class Validador {

    public static boolean ehEmailValido(String email) {
        int arroba = email.indexOf('@');
        return arroba > 0
                && arroba == email.lastIndexOf('@')
                && email.indexOf('.', arroba) > arroba + 1;
    }

    public static boolean ehSenhaForte(String senha) {
        if (senha.length() < 8) {
            return false;
        }
        boolean maiuscula = false, minuscula = false, digito = false;
        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (Character.isUpperCase(c)) {
                maiuscula = true;
            } else if (Character.isLowerCase(c)) {
                minuscula = true;
            } else if (Character.isDigit(c)) {
                digito = true;
            }
        }
        return maiuscula && minuscula && digito;
    }
}

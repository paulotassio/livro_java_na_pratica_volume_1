/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 4
 * No livro: arquivo Senha.java
 */
package questao4;

public class Senha {
    private final String texto;

    public Senha(String texto) {
        if (texto.length() < 8) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 8 caracteres.");
        }
        boolean maiuscula = false, digito = false;
        for (char c : texto.toCharArray()) {
            if (Character.isUpperCase(c)) {
                maiuscula = true;
            }
            if (Character.isDigit(c)) {
                digito = true;
            }
        }
        if (!maiuscula) {
            throw new IllegalArgumentException("A senha deve ter uma letra maiúscula.");
        }
        if (!digito) {
            throw new IllegalArgumentException("A senha deve ter um dígito.");
        }
        this.texto = texto;
    }
}

/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 3
 * No livro: arquivo Cpf.java
 */
package questao3;

public record Cpf(String numero) {

    public Cpf {
        numero = numero.replace(".", "").replace("-", "").strip();
        if (numero.length() != 11) {
            throw new CpfInvalidoException("O CPF deve ter 11 dígitos: " + numero);
        }
        if (numero.equals(String.valueOf(numero.charAt(0)).repeat(11))) {
            throw new CpfInvalidoException("CPF com todos os dígitos iguais: " + numero);
        }
    }
}

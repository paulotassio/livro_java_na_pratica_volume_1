/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        String[] testes = {"529.982.247-25", "123", "111.111.111-11"};
        for (String t : testes) {
            try {
                IO.println("Aceito: " + new Cpf(t));
            } catch (CpfInvalidoException e) {
                IO.println("Recusado: " + e.getMessage());
            }
        }
    }
}

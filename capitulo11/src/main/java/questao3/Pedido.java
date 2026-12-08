/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 3
 * No livro: arquivo Pedido.java
 */
package questao3;

public class Pedido {
    private static int totalRegistrados = 0;
    private String codigo;

    public void registrar() {
        totalRegistrados++;
        codigo = "PED-%04d".formatted(totalRegistrados);
    }

    public String getCodigo() {
        return codigo;
    }

    public static int getTotalRegistrados() {
        return totalRegistrados;
    }
}

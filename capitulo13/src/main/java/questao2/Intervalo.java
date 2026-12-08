/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 2
 * No livro: arquivo Intervalo.java
 */
package questao2;

public record Intervalo(int inicio, int fim) {

    public Intervalo {
        if (inicio > fim) {
            int aux = inicio;
            inicio = fim;
            fim = aux;
        }
    }

    public int tamanho() {
        return fim - inicio;
    }

    public boolean contem(int valor) {
        return valor >= inicio && valor <= fim;
    }

    public boolean sobrepoe(Intervalo outro) {
        return inicio <= outro.fim && outro.inicio <= fim;
    }
}

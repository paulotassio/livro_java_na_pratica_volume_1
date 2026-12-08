/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.2 — Interfaces
 * No livro: arquivo Servico.java
 */
package exemplo02;

public class Servico implements Tributavel {
    private final String descricao;
    private final double horas;
    private final double valorHora;

    public Servico(String descricao, double horas, double valorHora) {
        this.descricao = descricao;
        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularImposto() {
        return horas * valorHora * 0.05;   // ISS de 5%
    }

    @Override
    public String identificacao() {
        return "Serviço: " + descricao;
    }
}

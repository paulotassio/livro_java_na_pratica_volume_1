/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.2 — Interfaces
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    double totalDeImpostos(Tributavel[] itens) {
        double total = 0;
        for (Tributavel t : itens) {
            IO.println("%-28s R$ %7.2f".formatted(t.identificacao(), t.calcularImposto()));
            total += t.calcularImposto();
        }
        return total;
    }

    void main() {
        Tributavel[] itens = {
            new Produto("Notebook", 3500),
            new Servico("Instalação de rede", 6, 90),
            new Produto("Mouse", 80)
        };
        IO.println("Total de impostos: R$ %.2f".formatted(totalDeImpostos(itens)));
    }
}

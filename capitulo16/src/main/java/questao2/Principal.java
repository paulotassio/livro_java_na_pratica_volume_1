/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void desligarTodos(Desligavel[] aparelhos) {
        for (Desligavel d : aparelhos) {
            d.desligar();
        }
    }

    void main() {
        Televisao tv = new Televisao();
        ArCondicionado ar = new ArCondicionado();
        tv.alternar();
        ar.ligar();
        ar.setTemperatura(20);
        IO.println(tv + " | " + ar);
        desligarTodos(new Desligavel[]{tv, ar});
        IO.println(tv + " | " + ar);
    }
}

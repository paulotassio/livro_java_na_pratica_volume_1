/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.1 — Uma referência, várias formas
 * No livro: arquivo Gato.java
 */
package exemplo01;

public class Gato extends Animal {

    @Override
    public void fazerSom() {
        IO.println("O gato mia: miau!");
    }
}

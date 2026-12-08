/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.1 — Uma referência, várias formas
 * No livro: arquivo Cachorro.java
 */
package exemplo01;

public class Cachorro extends Animal {

    @Override
    public void fazerSom() {
        IO.println("O cachorro late: au, au!");
    }
}

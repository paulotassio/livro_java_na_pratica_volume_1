/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.1 — Uma referência, várias formas
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Animal a1 = new Cachorro();
        Animal a2 = new Gato();
        Animal a3 = new Animal();
        a1.fazerSom();
        a2.fazerSom();
        a3.fazerSom();
    }
}

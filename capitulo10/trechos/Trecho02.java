/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Exercícios práticos — enunciado da questão 5
 * Código do enunciado do exercício (para corrigir ou analisar).
 */
public class Principal {

    void main() {
        Lampada sala = new Lampada();
        Lampada cozinha = sala;
        cozinha.ligar();
        IO.println(sala.estado());
        Lampada quarto = new Lampada();
        IO.println(quarto.estado());
        IO.println(sala == cozinha);
    }
}

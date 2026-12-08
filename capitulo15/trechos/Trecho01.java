/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Exercícios práticos — enunciado da questão 5
 * Código do enunciado do exercício (para corrigir ou analisar).
 */
public class Principal {

    void main() {
        Pagamento[] lista = { new Cartao(2), new Pix(), new Cartao(5) };
        for (Pagamento p : lista) {
            Cartao c = (Cartao) p;
            IO.println(c.getParcelas());
        }
    }
}

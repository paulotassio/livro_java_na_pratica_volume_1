/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.3 — Getters e setters
 * No livro: arquivo Produto.java
 */
package exemplo04;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            IO.println("Nome inválido; mantido: " + this.nome);
            return;
        }
        this.nome = nome.strip();
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            IO.println("Preço inválido; mantido: " + this.preco);
            return;
        }
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void darEntrada(int unidades) {
        if (unidades > 0) {
            quantidade += unidades;
        }
    }

    public boolean vender(int unidades) {
        if (unidades <= 0 || unidades > quantidade) {
            return false;
        }
        quantidade -= unidades;
        return true;
    }
}

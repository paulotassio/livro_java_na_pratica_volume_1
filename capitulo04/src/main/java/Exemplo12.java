/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.6 — Caixas de diálogo
 * Abre caixas de diálogo (janelas): execute no NetBeans e responda nas janelas.
 */
import javax.swing.JOptionPane;

void main() {
    String nome = JOptionPane.showInputDialog("Qual é o seu nome?");
    JOptionPane.showMessageDialog(null, "Olá, " + nome + "!");
}

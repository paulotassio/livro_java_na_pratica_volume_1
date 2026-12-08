/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.3 — Vários catch
 * Valores digitados no exemplo do livro: 10 | 0
 */
void main() {
    int[] estoque = {12, 5, 30};
    try {
        int posicao = Integer.parseInt(IO.readln("Posição do produto (0 a 2): "));
        int caixas = Integer.parseInt(IO.readln("Dividir em quantas caixas? "));
        IO.println("Por caixa: " + estoque[posicao] / caixas);
    } catch (NumberFormatException e) {
        IO.println("Digite apenas números inteiros.");
    } catch (ArrayIndexOutOfBoundsException e) {
        IO.println("Não existe produto nessa posição.");
    } catch (ArithmeticException e) {
        IO.println("O número de caixas não pode ser zero.");
    }
}

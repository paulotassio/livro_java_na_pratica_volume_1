/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.1 — O que é uma exceção
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
int converter(String texto) {
    return Integer.parseInt(texto);
}

void main() {
    IO.println("Início");
    int n = converter("doze");
    IO.println("Número: " + n);
    IO.println("Fim");
}

/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.1 — Lançando uma exceção com throw
 */
void verificarIdade(int idade) {
    if (idade < 0) {
        throw new IllegalArgumentException("A idade não pode ser negativa: " + idade);
    }
    if (idade < 18) {
        throw new IllegalArgumentException("Acesso permitido apenas para maiores de idade.");
    }
    IO.println("Acesso permitido!");
}

void main() {
    int[] idades = {25, 15, -3};
    for (int idade : idades) {
        try {
            verificarIdade(idade);
        } catch (IllegalArgumentException e) {
            IO.println("Recusado: " + e.getMessage());
        }
    }
}

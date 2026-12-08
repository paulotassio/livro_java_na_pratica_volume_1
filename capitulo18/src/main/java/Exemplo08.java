/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.6 — O bloco finally
 */
void processar(String valor) {
    IO.println("Processando \"" + valor + "\"…");
    try {
        int n = Integer.parseInt(valor);
        IO.println("  100 / " + n + " = " + 100 / n);
    } catch (NumberFormatException | ArithmeticException e) {
        IO.println("  Falhou: " + e.getClass().getSimpleName());
    } finally {
        IO.println("  Registro gravado no log.");
    }
}

void main() {
    processar("4");
    processar("zero");
    processar("0");
}

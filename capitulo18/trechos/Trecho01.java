/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.3 — Vários catch
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
} catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
    IO.println("Dados inválidos: " + e.getMessage());
}

/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.1 — Caminhos
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
Path a = Path.of("clientes.txt");                    // relativo
Path b = Path.of("dados", "2026", "vendas.csv");     // relativo, com pastas
Path c = Path.of("C:/Users/ana/Documents/notas.txt"); // absoluto (Windows)

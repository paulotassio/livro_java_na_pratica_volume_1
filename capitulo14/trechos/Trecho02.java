/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.3 — O construtor da subclasse e o super
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
public RoboExplorador(String nome, String numeroSerie, String fabricante, int autonomiaHoras) {
    String serie = numeroSerie.strip().toUpperCase();
    LocalDate hoje = LocalDate.now();
    super(nome, serie, hoje, fabricante);
    this.autonomiaHoras = Math.max(autonomiaHoras, 1);
}

/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.7 — Os argumentos do main
 * Argumentos usados no livro: Ana Bruno (no NetBeans: Properties → Run → Arguments)
 */
void main(String[] args) {
    IO.println("Argumentos recebidos: " + args.length);
    for (String nome : args) {
        IO.println("Olá, " + nome + "!");
    }
}

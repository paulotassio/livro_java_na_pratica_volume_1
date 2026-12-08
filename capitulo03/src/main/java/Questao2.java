/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Gabarito — Questão 2
 */
void main() {
    int duracao = 230;
    int inicio = 19;
    int horas = duracao / 60;
    int minutos = duracao % 60;
    IO.println("Duração: " + horas + " h e " + minutos + " min");
    IO.println("Término: " + (inicio + horas) + "h" + minutos);
}

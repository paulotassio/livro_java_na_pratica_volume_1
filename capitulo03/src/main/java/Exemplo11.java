/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.4 — Operadores aritméticos
 */
void main() {
    int totalMinutos = 135;
    int horas = totalMinutos / 60;
    int minutos = totalMinutos % 60;
    IO.println(totalMinutos + " minutos = " + horas + " h e " + minutos + " min");
    IO.println("17 % 2 = " + 17 % 2);
    IO.println("18 % 2 = " + 18 % 2);
}

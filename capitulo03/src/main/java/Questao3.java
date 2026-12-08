/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Gabarito — Questão 3
 */
void main() {
    double raio = 2.5;
    double area = Math.PI * Math.pow(raio, 2);
    double perimetro = 2 * Math.PI * raio;
    IO.println("Área: " + area);
    IO.println("Perímetro: " + perimetro);
    IO.println("Área arredondada: " + Math.round(area));
}

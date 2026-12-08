/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.7 — Conversão de tipos
 */
void main() {
    String textoIdade = "30";
    String textoAltura = "1.68";

    int idade = Integer.parseInt(textoIdade);
    double altura = Double.parseDouble(textoAltura);

    IO.println(idade + 1);
    IO.println(altura * 2);
    IO.println(textoIdade + 1);
}

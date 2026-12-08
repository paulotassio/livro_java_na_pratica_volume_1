/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Seção 3.5 — Atribuição composta, incremento e decremento
 */
void main() {
    double saldo = 100.0;
    saldo += 50;      // depósito
    saldo -= 30;      // saque
    saldo *= 1.01;    // rendimento de 1%
    IO.println("Saldo: " + saldo);

    int contador = 0;
    contador++;
    contador++;
    contador--;
    IO.println("Contador: " + contador);
}

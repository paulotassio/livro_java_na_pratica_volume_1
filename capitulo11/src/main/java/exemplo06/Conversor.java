/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.5 — Membros estáticos
 * No livro: arquivo Conversor.java
 */
package exemplo06;

public class Conversor {

    public static double celsiusParaFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    public static double kmParaMilhas(double km) {
        return km * 0.621371;
    }

    public static double lerDouble(String mensagem) {
        return Double.parseDouble(IO.readln(mensagem).replace(",", "."));
    }
}

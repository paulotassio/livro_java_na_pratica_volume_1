/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.5 — Comparando textos
 */
void main() {
    IO.println("Ana".compareTo("Bruno") < 0);
    IO.println("Carlos".compareTo("Bruno") > 0);
    IO.println("Ana".compareTo("Ana"));
    IO.println("ana".compareToIgnoreCase("ANA"));
}

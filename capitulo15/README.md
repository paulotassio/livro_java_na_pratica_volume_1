# Capítulo 15 — Polimorfismo e pattern matching

Projeto do NetBeans com os programas do Capítulo 15 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 15.1 — Uma referência, várias formas | Animal.java, Cachorro.java, Gato.java, Principal.java |  |
| `exemplo02/` | Seção 15.2 — Por que isso é tão útil | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java |  |
| `exemplo03/` | Seção 15.3 — Conversões entre tipos: upcasting e downcasting | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java | não compila de propósito (fora do projeto) |
| `exemplo04/` | Seção 15.3 — Conversões entre tipos: upcasting e downcasting | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java |  |
| `exemplo05/` | Seção 15.3 — Conversões entre tipos: upcasting e downcasting | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java |  |
| `exemplo06/` | Seção 15.4 — switch com padrões de tipo | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java |  |
| `exemplo07/` | Seção 15.5 — Padrões de record | Circulo.java, Principal.java, Retangulo.java |  |
| `trechos/Trecho01.java` | Exercícios práticos, enunciado da questão 5 |  | fora do projeto |
| `questao1/` | Gabarito, Questão 1 | Circulo.java, Forma.java, Principal.java, Retangulo.java, Triangulo.java |  |
| `questao2/` | Gabarito, Questão 2 | Pagamento.java, Pix.java, Principal.java, ValePresente.java |  |
| `questao3/` | Gabarito, Questão 3 | Email.java, Notificacao.java, Principal.java, Push.java, Sms.java |  |
| `questao4/` | Gabarito, Questão 4 | Circulo.java, Principal.java, Retangulo.java, Triangulo.java |  |
| `questao5/` | Gabarito, Questão 5 | Cartao.java, Pagamento.java, Pix.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

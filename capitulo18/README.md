# Capítulo 18 — Capturando exceções

Projeto do NetBeans com os programas do Capítulo 18 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 18.1 — O que é uma exceção |  | termina com exceção de propósito |
| `Exemplo02.java` | Seção 18.2 — try e catch |  | pede dados ao usuário |
| `Exemplo03.java` | Seção 18.2 — try e catch |  | pede dados ao usuário |
| `Exemplo04.java` | Seção 18.2 — try e catch |  | pede dados ao usuário |
| `Exemplo05.java` | Seção 18.3 — Vários catch |  | pede dados ao usuário |
| `trechos/Trecho01.java` | Seção 18.3 — Vários catch |  | fora do projeto |
| `Exemplo06.java` | Seção 18.5 — Exceções verificadas e não verificadas |  | não compila de propósito (fora do projeto) |
| `Exemplo07.java` | Seção 18.5 — Exceções verificadas e não verificadas |  |  |
| `Exemplo08.java` | Seção 18.6 — O bloco finally |  |  |
| `Exemplo09.java` | Seção 18.7 — try-with-resources |  |  |
| `trechos/Trecho02.java` | Exercícios práticos, enunciado da questão 4 |  | fora do projeto |
| `Questao1.java` | Gabarito, Questão 1 |  | pede dados ao usuário |
| `Questao2.java` | Gabarito, Questão 2 |  | pede dados ao usuário |
| `Questao3.java` | Gabarito, Questão 3 |  | pede dados ao usuário |
| `Questao4.java` | Gabarito, Questão 4 |  | pede dados ao usuário |
| `Questao5.java` | Gabarito, Questão 5 |  | pede dados ao usuário |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

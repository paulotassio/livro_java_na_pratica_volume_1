# Capítulo 13 — Records e enumerações

Projeto do NetBeans com os programas do Capítulo 13 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 13.1 — Records: classes de dados em uma linha | Ponto.java, Principal.java |  |
| `exemplo02/` | Seção 13.2 — Validação e métodos em records | Dinheiro.java, Principal.java |  |
| `exemplo03/` | Seção 13.4 — Enumerações | DiaSemana.java, Principal.java |  |
| `exemplo04/` | Seção 13.5 — Enumerações com atributos e métodos | Principal.java, Tamanho.java | pede dados ao usuário |
| `exemplo05/` | Seção 13.6 — Enumerações e switch | Principal.java, StatusPedido.java |  |
| `questao1/` | Gabarito, Questão 1 | Endereco.java, Principal.java |  |
| `questao2/` | Gabarito, Questão 2 | Intervalo.java, Principal.java |  |
| `questao3/` | Gabarito, Questão 3 | Planeta.java, Principal.java | pede dados ao usuário |
| `questao4/` | Gabarito, Questão 4 | FormaPagamento.java, Principal.java |  |
| `questao5/` | Gabarito, Questão 5 | Principal.java, Semaforo.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

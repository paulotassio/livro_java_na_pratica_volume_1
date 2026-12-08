# Capítulo 19 — Lançando e criando exceções

Projeto do NetBeans com os programas do Capítulo 19 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 19.1 — Lançando uma exceção com throw |  |  |
| `exemplo02/` | Seção 19.2 — Recusando valores inválidos | Principal.java, Produto.java |  |
| `Exemplo03.java` | Seção 19.3 — Declarando exceções com throws |  |  |
| `exemplo04/` | Seção 19.4 — Criando as suas próprias exceções | Conta.java, Principal.java, SaldoInsuficienteException.java |  |
| `exemplo05/` | Seção 19.6 — Encadeando exceções | Configuracao.java, ConfiguracaoException.java, Principal.java |  |
| `questao1/` | Gabarito, Questão 1 | Principal.java, Retangulo.java |  |
| `questao2/` | Gabarito, Questão 2 | EstoqueInsuficienteException.java, Principal.java, Produto.java |  |
| `questao3/` | Gabarito, Questão 3 | Cpf.java, CpfInvalidoException.java, Principal.java |  |
| `questao4/` | Gabarito, Questão 4 | Principal.java, Senha.java | pede dados ao usuário |
| `questao5/` | Gabarito, Questão 5 | Agenda.java, Compromisso.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

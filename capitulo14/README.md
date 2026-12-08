# Capítulo 14 — Herança e a classe Object

Projeto do NetBeans com os programas do Capítulo 14 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 14.1 — Superclasse e subclasse |  | fora do projeto |
| `exemplo01/` | Seção 14.2 — Um exemplo com robôs | Principal.java, Robo.java, RoboDomestico.java, RoboExplorador.java |  |
| `trechos/Trecho02.java` | Seção 14.3 — O construtor da subclasse e o super |  | fora do projeto |
| `exemplo02/` | Seção 14.5 — Sobrescrita de métodos | Principal.java, Robo.java, RoboDomestico.java |  |
| `exemplo03/` | Seção 14.5 — Sobrescrita de métodos | Principal.java, Robo.java, RoboDomestico.java | não compila de propósito (fora do projeto) |
| `exemplo04/` | Seção 14.6 — A classe Object | Pessoa.java, Principal.java |  |
| `exemplo05/` | Seção 14.6 — A classe Object | Pessoa.java, PessoaFisica.java, PessoaJuridica.java, Principal.java |  |
| `trechos/Trecho03.java` | Seção 14.7 — Impedindo a herança: final |  | fora do projeto |
| `trechos/Trecho04.java` | Exercícios práticos, enunciado da questão 5 |  | fora do projeto |
| `questao1/` | Gabarito, Questão 1 | Carro.java, Moto.java, Principal.java, Veiculo.java |  |
| `questao2/` | Gabarito, Questão 2 | Funcionario.java, Gerente.java, Principal.java, Vendedor.java |  |
| `questao3/` | Gabarito, Questão 3 | Principal.java, Produto.java |  |
| `questao4/` | Gabarito, Questão 4 | ContaBancaria.java, ContaEspecial.java, Principal.java |  |
| `questao5/` | Gabarito, Questão 5 | Pessoa.java, PessoaFisica.java, PessoaJuridica.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

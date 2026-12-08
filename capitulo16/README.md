# Capítulo 16 — Classes abstratas, interfaces e classes seladas

Projeto do NetBeans com os programas do Capítulo 16 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 16.1 — Classes abstratas | Circulo.java, Forma.java, Principal.java, Retangulo.java |  |
| `exemplo02/` | Seção 16.2 — Interfaces | Principal.java, Produto.java, Servico.java, Tributavel.java |  |
| `trechos/Trecho01.java` | Seção 16.2 — Interfaces |  | fora do projeto |
| `exemplo03/` | Seção 16.3 — Interfaces do próprio Java: Comparable | Aluno.java, Principal.java |  |
| `exemplo04/` | Seção 16.4 — Acoplamento fraco | Loja.java, Notificador.java, NotificadorEmail.java, NotificadorSms.java, Principal.java |  |
| `exemplo05/` | Seção 16.6 — Classes seladas | Boleto.java, Cartao.java, Pagamento.java, Pix.java, Principal.java |  |
| `questao1/` | Gabarito, Questão 1 | Estagiario.java, Funcionario.java, Gerente.java, Principal.java, Vendedor.java |  |
| `questao2/` | Gabarito, Questão 2 | ArCondicionado.java, Desligavel.java, Principal.java, Televisao.java |  |
| `questao3/` | Gabarito, Questão 3 | Principal.java, Produto.java |  |
| `questao4/` | Gabarito, Questão 4 | Caixa.java, Desconto.java, DescontoFixo.java, DescontoPercentual.java, Principal.java, SemDesconto.java |  |
| `questao5/` | Gabarito, Questão 5 | Caminhao.java, Carro.java, Moto.java, Principal.java, Veiculo.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.

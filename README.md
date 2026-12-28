# Exercício Java — Pedra, Papel e Tesoura

Exercício de console em Java. O jogador escolhe papel, pedra ou tesoura, o programa sorteia a jogada do computador e informa vitória, derrota ou empate. A partida se repete até a opção de sair.

As escolhas ficam em um `Map`. O resultado usa a diferença entre as jogadas e o operador de módulo.

## Como executar

É necessário Java 11 ou superior, porque o código usa `Map.of`.

```bash
javac src/Main.java
java -cp src Main
```

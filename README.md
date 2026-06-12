# SENAI RPG

SENAI RPG é um projeto acadêmico desenvolvido em Java com JavaFX para demonstrar conceitos de desenvolvimento de jogos 2D, interação com personagens não jogáveis (NPCs) e estrutura básica de um jogo em uma interface desktop.

## Visão geral

Este projeto tem como objetivo proporcionar uma experiência simples de exploração em ambiente 2D, com:
- movimentação do personagem pelo mapa
- interação com NPCs
- sistema básico de diálogo
- renderização de cenário e HUD
- colisão simples para controle de navegação

A aplicação é iniciada pela classe principal em `com.senai.App`.

## Tecnologias utilizadas

- Java 21
- Maven
- JavaFX

## Requisitos do sistema

Antes de executar o projeto, certifique-se de que os seguintes itens estejam instalados:
- JDK 21 ou superior
- Maven

## Como executar

1. Clone o repositório:
   ```bash
   git clone <url-do-repositorio>
   cd senairpg
   ```

2. Execute o projeto com Maven:
   ```bash
   mvn clean javafx:run
   ```

## Controles

- W, A, S, D: movimentação do personagem
- E: interagir com o NPC

## Estrutura do projeto

```text
src/
  main/
    java/
      com/senai/
        App.java
        game/
          Game.java
          Player.java
          NPC.java
          components/
          maps/
    resources/
      maps/
      sprites/
```

## Funcionalidades atuais

- renderização do mapa em tela
- controle de personagem via teclado
- colisão básica no cenário
- diálogo com NPCs
- animações simples de movimento

## Próximos passos

O projeto pode ser expandido com:
- novos mapas e ambientes
- mais NPCs e interações
- sistema de missões
- inventário e progresso do jogador
- combate e mecânicas de RPG

## Licença

Este projeto é de uso acadêmico e pode ser adaptado conforme necessidade do desenvolvimento.

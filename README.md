# Maintenance

[![Versão](https://img.shields.io/github/release/kennytv/Maintenance.svg)](https://github.com/kennytv/Maintenance/releases)
![Estado da compilação](https://github.com/kennytv/Maintenance/workflows/Build/badge.svg)

O Maintenance permite ativar o modo de manutenção em servidores Minecraft, com mensagens personalizadas, ícone próprio e temporizadores.

O projeto oferece suporte a Paper, Spigot (com funcionalidade limitada), BungeeCord, Sponge e Velocity.

## Funcionalidades

- Mensagem MOTD e ícone personalizados enquanto o servidor está em manutenção.
- Temporizadores para ativar e desativar automaticamente o modo de manutenção.
- Variável `%TIMER%` para mostrar o tempo restante na mensagem da lista de servidores.
- Lista de jogadores autorizados a entrar mesmo durante a manutenção.
- Arquivo de idioma para personalizar as mensagens.
- Integrações específicas para BungeeCord e Velocity:
  - Ativação da manutenção em um único servidor ou globalmente.
  - Sincronização entre várias instâncias de proxy por meio de Redis.
  - Integração com PlaceholderAPI por meio do MaintenanceAddon.

## Comandos no Paper

O comando principal é `/maintenance`. Os subcomandos desta versão estão em português:

- `/maintenance ativar` e `/maintenance desativar`
- `/maintenance status`
- `/maintenance iniciar <tempo>`, `/maintenance encerrar <tempo>` e `/maintenance agendar <tempo> <duração>`
- `/maintenance desligar <tempo>` para agendar o encerramento do servidor
- `/maintenance cancelar` para cancelar um desligamento ou temporizador
- `/maintenance adicionar <jogador>`, `/maintenance remover <jogador>` e `/maintenance lista`
- `/maintenance motivo <texto>`, `/maintenance recarregar` e `/maintenance ajuda`

No fim de um desligamento agendado, a manutenção é ativada e o processo do servidor é encerrado. O plugin não reinicia o servidor; uma eventual inicialização automática depende exclusivamente da configuração do painel de hospedagem.

## Compilação

Para compilar o projeto, clone o repositório e execute `./gradlew build`. É necessário JDK 21 ou superior.

## Licença

Este projeto é distribuído sob a licença [GNU General Public License v3](LICENSE.txt).

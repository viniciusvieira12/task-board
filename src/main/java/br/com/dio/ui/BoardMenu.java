package br.com.dio.ui;

import br.com.dio.dto.BoardColumnInfoDTO;
import br.com.dio.persistence.entity.BoardColumnEntity;
import br.com.dio.persistence.entity.BoardEntity;
import br.com.dio.persistence.entity.CardEntity;
import br.com.dio.service.BoardColumnQueryService;
import br.com.dio.service.BoardQueryService;
import br.com.dio.service.CardQueryService;
import br.com.dio.service.CardService;
import lombok.AllArgsConstructor;

import java.sql.SQLException;
import java.util.Scanner;

import static br.com.dio.persistence.config.ConnectionConfig.getConnection;

@AllArgsConstructor
public class BoardMenu {

    private final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
    // Entidade Board que representa o quadro atual em uso
    private final BoardEntity board;

    // Exibe o menu e trata as opções escolhidas pelo usuário
    public void execute() {
        try {
            System.out.printf("Bem-vindo ao board %s! Escolha a operação desejada:\n", board.getId());
            int option = -1;
            while (option != 9) {
                // Menu de opções para manipulação do board e cards
                System.out.println("1 - Adicionar um novo card");
                System.out.println("2 - Avançar card para próxima coluna");
                System.out.println("3 - Bloquear um card");
                System.out.println("4 - Desbloquear um card");
                System.out.println("5 - Cancelar um card");
                System.out.println("6 - Mostrar informações do board");
                System.out.println("7 - Mostrar coluna com seus cards");
                System.out.println("8 - Mostrar detalhes de um card");
                System.out.println("9 - Voltar ao menu anterior");
                System.out.println("10 - Sair");
                option = scanner.nextInt();

                // Tratamento da opção escolhida
                switch (option) {
                    case 1 -> createCard();
                    case 2 -> moveCardToNextColumn();
                    case 3 -> blockCard();
                    case 4 -> unblockCard();
                    case 5 -> cancelCard();
                    case 6 -> showBoardDetails();
                    case 7 -> showColumnDetails();
                    case 8 -> showCardDetails();
                    case 9 -> System.out.println("Retornando ao menu anterior...");
                    case 10 -> System.exit(0);
                    default -> System.out.println("Opção inválida, tente novamente.");
                }
            }
        } catch (SQLException ex) {
            // Exceções de banco são impressas e o programa termina com erro
            ex.printStackTrace();
            System.exit(1);
        }
    }

    // Criação de um novo card no board atual
    private void createCard() throws SQLException {
        var card = new CardEntity();
        System.out.println("Digite o título do card:");
        card.setTitle(scanner.next());
        System.out.println("Digite a descrição do card:");
        card.setDescription(scanner.next());
        card.setBoardColumn(board.getInitialColumn()); // define a coluna inicial

        try (var connection = getConnection()) {
            new CardService(connection).create(card);
            System.out.println("Card criado com sucesso!");
        }
    }

    // Avança o card informado para a próxima coluna do board
    private void moveCardToNextColumn() throws SQLException {
        System.out.println("Informe o ID do card para mover para a próxima coluna:");
        var cardId = scanner.nextLong();

        // Mapeia colunas para DTOs com informações necessárias para a lógica
        var columnsInfo = board.getBoardColumns().stream()
                .map(c -> new BoardColumnInfoDTO(c.getId(), c.getOrder(), c.getKind()))
                .toList();

        try (var connection = getConnection()) {
            new CardService(connection).moveToNextColumn(cardId, columnsInfo);
            System.out.println("Card movido com sucesso!");
        } catch (RuntimeException ex) {
            // Exibe mensagem de erro, por exemplo se o card estiver bloqueado ou finalizado
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    // Bloqueia um card, informando o motivo
    private void blockCard() throws SQLException {
        System.out.println("Digite o ID do card que deseja bloquear:");
        var cardId = scanner.nextLong();
        System.out.println("Informe o motivo do bloqueio:");
        var reason = scanner.next();

        var columnsInfo = board.getBoardColumns().stream()
                .map(c -> new BoardColumnInfoDTO(c.getId(), c.getOrder(), c.getKind()))
                .toList();

        try (var connection = getConnection()) {
            new CardService(connection).block(cardId, reason, columnsInfo);
            System.out.println("Card bloqueado com sucesso!");
        } catch (RuntimeException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    // Desbloqueia um card, informando o motivo do desbloqueio
    private void unblockCard() throws SQLException {
        System.out.println("Digite o ID do card que deseja desbloquear:");
        var cardId = scanner.nextLong();
        System.out.println("Informe o motivo do desbloqueio:");
        var reason = scanner.next();

        try (var connection = getConnection()) {
            new CardService(connection).unblock(cardId, reason);
            System.out.println("Card desbloqueado com sucesso!");
        } catch (RuntimeException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    // Move um card para a coluna de cancelamento
    private void cancelCard() throws SQLException {
        System.out.println("Informe o ID do card que deseja cancelar:");
        var cardId = scanner.nextLong();
        var cancelColumn = board.getCancelColumn();

        var columnsInfo = board.getBoardColumns().stream()
                .map(c -> new BoardColumnInfoDTO(c.getId(), c.getOrder(), c.getKind()))
                .toList();

        try (var connection = getConnection()) {
            new CardService(connection).cancel(cardId, cancelColumn.getId(), columnsInfo);
            System.out.println("Card cancelado com sucesso!");
        } catch (RuntimeException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    // Mostra as informações resumidas do board atual
    private void showBoardDetails() throws SQLException {
        try (var connection = getConnection()) {
            var optional = new BoardQueryService(connection).showBoardDetails(board.getId());
            optional.ifPresentOrElse(
                    b -> {
                        System.out.printf("Board [%s] - %s\n", b.id(), b.name());
                        b.columns().forEach(c -> System.out.printf("Coluna %s (%s): %d cards\n", c.name(), c.kind(), c.cardsAmount()));
                    },
                    () -> System.out.println("Board não encontrado.")
            );
        }
    }

    // Mostra os cards presentes em uma coluna escolhida pelo usuário
    private void showColumnDetails() throws SQLException {
        var columnIds = board.getBoardColumns().stream().map(BoardColumnEntity::getId).toList();
        Long selectedColumnId = null;

        while (selectedColumnId == null || !columnIds.contains(selectedColumnId)) {
            System.out.printf("Escolha uma coluna do board '%s' pelo ID:\n", board.getName());
            board.getBoardColumns().forEach(c -> System.out.printf("%d - %s [%s]\n", c.getId(), c.getName(), c.getKind()));
            selectedColumnId = scanner.nextLong();
        }

        try (var connection = getConnection()) {
            var columnOpt = new BoardColumnQueryService(connection).findById(selectedColumnId);
            columnOpt.ifPresentOrElse(
                    col -> {
                        System.out.printf("Coluna %s (%s):\n", col.getName(), col.getKind());
                        col.getCards().forEach(card -> System.out.printf("Card %d - %s\nDescrição: %s\n", card.getId(), card.getTitle(), card.getDescription()));
                    },
                    () -> System.out.println("Coluna não encontrada.")
            );
        }
    }

    // Exibe detalhes completos de um card escolhido
    private void showCardDetails() throws SQLException {
        System.out.println("Informe o ID do card para visualizar:");
        var cardId = scanner.nextLong();

        try (var connection = getConnection()) {
            new CardQueryService(connection).findById(cardId)
                    .ifPresentOrElse(
                            card -> {
                                System.out.printf("Card %d - %s\n", card.id(), card.title());
                                System.out.printf("Descrição: %s\n", card.description());
                                System.out.println(card.blocked() ? "Status: BLOQUEADO. Motivo: " + card.blockReason() : "Status: Desbloqueado");
                                System.out.printf("Quantidade de bloqueios anteriores: %d\n", card.blocksAmount());
                                System.out.printf("Coluna atual: %d - %s\n", card.columnId(), card.columnName());
                            },
                            () -> System.out.printf("Nenhum card encontrado com o ID %d\n", cardId)
                    );
        }
    }
}

package br.com.dio.ui;

import br.com.dio.persistence.entity.BoardColumnEntity;
import br.com.dio.persistence.entity.BoardColumnKindEnum;
import br.com.dio.persistence.entity.BoardEntity;
import br.com.dio.service.BoardQueryService;
import br.com.dio.service.BoardService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static br.com.dio.persistence.config.ConnectionConfig.getConnection;
import static br.com.dio.persistence.entity.BoardColumnKindEnum.*;

public class MainMenu {

    private final Scanner scanner = new Scanner(System.in).useDelimiter("\n");

    public void execute() throws SQLException {
        System.out.println("=== Gerenciador de Boards ===");
        int escolha = -1;

        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Criar novo board");
            System.out.println("2 - Abrir board existente");
            System.out.println("3 - Remover board");
            System.out.println("4 - Sair do sistema");

            escolha = scanner.nextInt();

            switch (escolha) {
                case 1 -> createNewBoard();
                case 2 -> openExistingBoard();
                case 3 -> removeBoard();
                case 4 -> {
                    System.out.println("Saindo... Até logo!");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    // Cria um novo board com colunas padrão e adicionais opcionais
    private void createNewBoard() throws SQLException {
        var board = new BoardEntity();

        System.out.println("Digite o nome para o novo board:");
        board.setName(scanner.next());

        System.out.println("Quantas colunas adicionais além das padrão deseja criar? (0 para nenhuma)");
        int additionalCols = scanner.nextInt();

        List<BoardColumnEntity> boardColumns = new ArrayList<>();

        // Coluna inicial obrigatória
        System.out.println("Informe o nome da coluna inicial:");
        String initialName = scanner.next();
        boardColumns.add(buildColumn(initialName, INITIAL, 0));

        // Colunas pendentes adicionais
        for (int i = 0; i < additionalCols; i++) {
            System.out.println("Informe o nome da coluna de tarefas pendentes #" + (i + 1) + ":");
            String pendingName = scanner.next();
            boardColumns.add(buildColumn(pendingName, PENDING, i + 1));
        }

        // Coluna final
        System.out.println("Informe o nome da coluna final:");
        String finalName = scanner.next();
        boardColumns.add(buildColumn(finalName, FINAL, additionalCols + 1));

        // Coluna de cancelamento
        System.out.println("Informe o nome da coluna de cancelamento:");
        String cancelName = scanner.next();
        boardColumns.add(buildColumn(cancelName, CANCEL, additionalCols + 2));

        board.setBoardColumns(boardColumns);

        try (var connection = getConnection()) {
            var boardService = new BoardService(connection);
            boardService.insert(board);
            System.out.println("Board criado com sucesso!");
        }
    }

    // Abre menu do board selecionado pelo usuário
    private void openExistingBoard() throws SQLException {
        System.out.println("Digite o ID do board para abrir:");
        long boardId = scanner.nextLong();

        try (var connection = getConnection()) {
            var query = new BoardQueryService(connection);
            var boardOpt = query.findById(boardId);

            boardOpt.ifPresentOrElse(
                    board -> new BoardMenu(board).execute(),
                    () -> System.out.printf("Board com ID %d não encontrado.\n", boardId)
            );
        }
    }

    // Remove um board pelo ID informado
    private void removeBoard() throws SQLException {
        System.out.println("Informe o ID do board que deseja remover:");
        long boardId = scanner.nextLong();

        try (var connection = getConnection()) {
            var boardService = new BoardService(connection);
            boolean deleted = boardService.delete(boardId);

            if (deleted) {
                System.out.printf("Board com ID %d removido com sucesso.\n", boardId);
            } else {
                System.out.printf("Nenhum board encontrado com ID %d.\n", boardId);
            }
        }
    }

    // Para construir uma coluna com seus atributos
    private BoardColumnEntity buildColumn(String name, BoardColumnKindEnum kind, int order) {
        var column = new BoardColumnEntity();
        column.setName(name);
        column.setKind(kind);
        column.setOrder(order);
        return column;
    }
}

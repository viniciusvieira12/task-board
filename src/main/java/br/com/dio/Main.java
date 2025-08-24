package br.com.dio;

import br.com.dio.persistence.migration.MigrationStrategy;
import br.com.dio.ui.MainMenu;

import java.sql.Connection;
import java.sql.SQLException;

import static br.com.dio.persistence.config.ConnectionConfig.getConnection;

public class Main {

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            // Executa as migrações necessárias no banco para garantir que o esquema esteja atualizado
            new MigrationStrategy(conn).executeMigration();
        } catch (SQLException e) {
            // Tratamento de exceção para casos onde a conexão ou a migração falha
            System.err.println("Erro durante a execução das migrações: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }

        // Após garantir que o banco está atualizado, iniciamos a interface de usuário (menu principal)
        try {
            new MainMenu().execute();
        } catch (SQLException e) {
            // Caso ocorra erro ao interagir com o banco durante a execução do menu
            System.err.println("Erro ao executar o menu principal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

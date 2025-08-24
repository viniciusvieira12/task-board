package br.com.dio.persistence.config;

import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static lombok.AccessLevel.PRIVATE;

/**
 * Classe utilitária para gerenciar conexões JDBC com o banco de dados MySQL.
 * Utiliza o padrão Singleton para impedir instanciação.
 */
@NoArgsConstructor(access = PRIVATE) // Garante que a classe não possa ser instanciada
public final class ConnectionConfig {

    /**
     * Cria e retorna uma nova conexão JDBC com o banco MySQL.
     * A conexão é configurada para não auto-commitar transações.
     */
    public static Connection getConnection() throws SQLException {
        var url = "jdbc:mysql://localhost/board"; // URL do banco MySQL local
        var user = "root";                        // Usuário do banco
        var password = "root";            // Senha do banco

        var connection = DriverManager.getConnection(url, user, password);
        connection.setAutoCommit(false);          // Desativa o auto-commit para controle manual da transação

        return connection;
    }

}

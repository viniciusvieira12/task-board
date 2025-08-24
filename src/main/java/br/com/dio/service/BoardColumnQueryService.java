package br.com.dio.service;

import br.com.dio.persistence.dao.BoardColumnDAO;
import br.com.dio.persistence.entity.BoardColumnEntity;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

/**
 * Serviço para consulta de colunas do quadro (BoardColumn).
 * Encapsula a lógica de acesso ao DAO.
 */
@AllArgsConstructor
public class BoardColumnQueryService {

    // Conexão com o banco usada pelo DAO
    private final Connection connection;

    /**
     * Busca uma coluna pelo seu ID.
     * @param id Identificador da coluna
     * @return Optional com a entidade encontrada ou vazio se não existir
     * @throws SQLException Caso ocorra erro na consulta ao banco
     */
    public Optional<BoardColumnEntity> findById(final Long id) throws SQLException {
        var dao = new BoardColumnDAO(connection);
        return dao.findById(id);
    }

}

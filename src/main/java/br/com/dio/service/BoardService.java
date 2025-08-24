package br.com.dio.service;

import br.com.dio.persistence.dao.BoardColumnDAO;
import br.com.dio.persistence.dao.BoardDAO;
import br.com.dio.persistence.entity.BoardEntity;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Serviço para operações de criação e remoção de quadros (Board).
 * Controla transações envolvendo o quadro e suas colunas.
 */
@AllArgsConstructor
public class BoardService {

    private final Connection connection;

    // Insere um novo quadro junto com suas colunas, em uma transação.
    public BoardEntity insert(final BoardEntity entity) throws SQLException {
        var dao = new BoardDAO(connection);
        var boardColumnDAO = new BoardColumnDAO(connection);
        try{
            dao.insert(entity); // insere o quadro
            var columns = entity.getBoardColumns().stream().map(c -> {
                c.setBoard(entity); // associa o quadro às colunas
                return c;
            }).toList();
            for (var column :  columns){
                boardColumnDAO.insert(column); // insere as colunas
            }
            connection.commit(); // commit na transação
        } catch (SQLException e) {
            connection.rollback(); // rollback se erro ocorrer
            throw e;
        }
        return entity;
    }

    //Remove um quadro pelo ID se existir.
    public boolean delete(final Long id) throws SQLException {
        var dao = new BoardDAO(connection);
        try{
            if (!dao.exists(id)) {
                return false;
            }
            dao.delete(id);
            connection.commit();
            return true;
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        }
    }

}

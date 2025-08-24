package br.com.dio.persistence.dao;

import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.OffsetDateTime;

import static br.com.dio.persistence.converter.OffsetDateTimeConverter.toTimestamp;


//DAO responsável pelas operações relacionadas ao bloqueio e desbloqueio de cartões.
@AllArgsConstructor
public class BlockDAO {

    private final Connection connection; // Conexão com o banco de dados, injetada no construtor
    //Registra um bloqueio para um cartão específico.
    public void block(final String reason, final Long cardId) throws SQLException {
        var sql = "INSERT INTO BLOCKS (blocked_at, block_reason, card_id) VALUES (?, ?, ?);";
        try(var statement = connection.prepareStatement(sql)){
            var i = 1;
            statement.setTimestamp(i++, toTimestamp(OffsetDateTime.now())); // Data/hora atual em UTC
            statement.setString(i++, reason);                              // Motivo do bloqueio
            statement.setLong(i, cardId);                                  // ID do cartão
            statement.executeUpdate();
        }
    }
    /*
     * Registra o desbloqueio para um cartão específico.
     * Atualiza o registro de bloqueio que ainda não foi desbloqueado (unblock_reason é NULL).
     */
    public void unblock(final String reason, final Long cardId) throws SQLException{
        var sql = "UPDATE BLOCKS SET unblocked_at = ?, unblock_reason = ? WHERE card_id = ? AND unblock_reason IS NULL;";
        try(var statement = connection.prepareStatement(sql)){
            var i = 1;
            statement.setTimestamp(i++, toTimestamp(OffsetDateTime.now())); // Data/hora do desbloqueio
            statement.setString(i++, reason);                              // Motivo do desbloqueio
            statement.setLong(i, cardId);                                  // ID do cartão
            statement.executeUpdate();
        }
    }

}
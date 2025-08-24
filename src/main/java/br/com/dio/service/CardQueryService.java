package br.com.dio.service;

import br.com.dio.dto.CardDetailsDTO;
import br.com.dio.persistence.dao.CardDAO;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

/**
 * Serviço de consulta para cartões (Card).
 * Provê busca por ID retornando detalhes do cartão.
 */
@AllArgsConstructor
public class CardQueryService {

    private final Connection connection;

    // Busca um cartão pelo seu ID.
    public Optional<CardDetailsDTO> findById(final Long id) throws SQLException {
        var dao = new CardDAO(connection);
        return dao.findById(id);
    }

}

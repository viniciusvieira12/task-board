package br.com.dio.persistence.entity;

import lombok.Data;

/**
 * Representa uma tarefa (card) dentro de uma coluna do quadro.
 */
@Data
public class CardEntity {

    // Identificador único do card
    private Long id;

    // Título da tarefa
    private String title;

    // Descrição detalhada da tarefa
    private String description;

    // Coluna na qual essa tarefa está localizada
    private BoardColumnEntity boardColumn = new BoardColumnEntity();

}

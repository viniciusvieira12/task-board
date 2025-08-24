package br.com.dio.persistence.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma coluna de tarefas dentro de um quadro, como Inicial, Pendente, Final, Cancelada.
 */
@Data
public class BoardColumnEntity {

    // Identificador único da coluna
    private Long id;

    // Nome da coluna
    private String name;

    // Ordem da coluna para organização visual
    private int order;

    // Tipo da coluna (status da tarefa)
    private BoardColumnKindEnum kind;

    // Quadro ao qual esta coluna pertence
    private BoardEntity board = new BoardEntity();

    // Lista de tarefas (cards) nesta coluna - excluído do toString e equals/hashCode para evitar recursão
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<CardEntity> cards = new ArrayList<>();

}

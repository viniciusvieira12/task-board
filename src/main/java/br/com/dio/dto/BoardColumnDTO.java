package br.com.dio.dto;

import br.com.dio.persistence.entity.BoardColumnKindEnum;
/**
 * DTO (Data Transfer Object) para representar uma coluna no quadro de tarefas.
 */
public record BoardColumnDTO(Long id,
                             String name,
                             BoardColumnKindEnum kind, // Tipo da coluna, definido por um enum (ex: INICIAL, PENDENTE, FINAL, CANCELADA)
                             int cardsAmount // Quantidade de cartões/tarefas dentro dessa coluna
) {}
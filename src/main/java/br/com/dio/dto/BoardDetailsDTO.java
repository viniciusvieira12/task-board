package br.com.dio.dto;

import java.util.List;
/**
 * DTO que representa os detalhes completos de um quadro de tarefas.
 * Usado para exibir o quadro com todas as suas colunas.
 */
public record BoardDetailsDTO(Long id,
                              String name,
                              List<BoardColumnDTO> columns // Lista de colunas que pertencem a este quadro
) {}

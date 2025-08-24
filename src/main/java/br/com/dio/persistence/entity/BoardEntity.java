package br.com.dio.persistence.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static br.com.dio.persistence.entity.BoardColumnKindEnum.CANCEL;
import static br.com.dio.persistence.entity.BoardColumnKindEnum.INITIAL;

/**
 * Representa um quadro que contém várias colunas de tarefas.
 */
@Data
public class BoardEntity {

    // Identificador único do quadro
    private Long id;

    // Nome do quadro
    private String name;

    // Lista de colunas que pertencem ao quadro
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<BoardColumnEntity> boardColumns = new ArrayList<>();

    // Retorna a coluna do tipo Inicial
    public BoardColumnEntity getInitialColumn(){
        return getFilteredColumn(bc -> bc.getKind().equals(INITIAL));
    }

    // Retorna a coluna do tipo Cancel
    public BoardColumnEntity getCancelColumn(){
        return getFilteredColumn(bc -> bc.getKind().equals(CANCEL));
    }

    // Ffiltra colunas baseado em um predicado e retorna a primeira encontrada
    private BoardColumnEntity getFilteredColumn(Predicate<BoardColumnEntity> filter){
        return boardColumns.stream()
                .filter(filter)
                .findFirst()
                .orElseThrow(); // pode lançar NoSuchElementException se não achar
    }

}

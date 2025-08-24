package br.com.dio.persistence.entity;

import java.util.stream.Stream;


// Enum que representa os tipos possíveis de colunas no quadro de tarefas.
public enum BoardColumnKindEnum {

    INITIAL,  // Coluna inicial (ex: tarefas recém-criadas)
    FINAL,    // Coluna final (tarefas concluídas)
    CANCEL,   // Coluna para tarefas canceladas
    PENDING;  // Coluna para tarefas pendentes (em andamento)

    // Busca o enum pelo nome (string) e lança exceção se não encontrado.
    public static BoardColumnKindEnum findByName(final String name){
        return Stream.of(BoardColumnKindEnum.values())
                .filter(b -> b.name().equals(name))
                .findFirst()
                .orElseThrow();
    }

}

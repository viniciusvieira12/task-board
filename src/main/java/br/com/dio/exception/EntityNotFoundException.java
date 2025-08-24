package br.com.dio.exception;

/**
 * Exceção customizada lançada quando uma entidade (ex: tarefa, coluna, quadro) não é encontrada.
 * Usada para sinalizar erros de busca ou consulta.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }

}
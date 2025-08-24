package br.com.dio.exception;

/**
 * Exceção customizada lançada quando uma operação inválida é feita em um cartão bloqueado.
 * Extende RuntimeException para indicar erro em tempo de execução.
 */
public class CardBlockedException extends RuntimeException{

    /**
     * Construtor que recebe uma mensagem detalhando o motivo da exceção.
     *
     * @param message Mensagem explicativa da exceção
     */
    public CardBlockedException(final String message) {
        super(message);
    }
}
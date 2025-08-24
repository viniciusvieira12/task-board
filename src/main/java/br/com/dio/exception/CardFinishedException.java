package br.com.dio.exception;

/**
 * Exceção customizada lançada quando uma operação inválida é tentada em um cartão finalizado.
 * Estende RuntimeException para representar um erro em tempo de execução.
 */
public class CardFinishedException extends RuntimeException {

    /**
     * Construtor que recebe uma mensagem detalhando o motivo da exceção.
     *
     * @param message Mensagem explicativa da exceção
     */
    public CardFinishedException(final String message) {
        super(message);
    }
}
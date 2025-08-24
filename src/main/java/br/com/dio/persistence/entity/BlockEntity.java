package br.com.dio.persistence.entity;

import lombok.Data;

import java.time.OffsetDateTime;

/**
 * Representa um bloqueio aplicado a um cartão.
 * Contém informações sobre o momento do bloqueio, motivo, e possível desbloqueio.
 */
@Data
public class BlockEntity {

    // Identificador único do bloqueio
    private Long id;

    // Data e hora em que o bloqueio foi aplicado
    private OffsetDateTime blockedAt;

    // Motivo pelo qual o cartão foi bloqueado
    private String blockReason;

    // Data e hora em que o bloqueio foi removido (desbloqueio)
    private OffsetDateTime unblockedAt;

    // Motivo pelo qual o bloqueio foi removido
    private String unblockReason;

}

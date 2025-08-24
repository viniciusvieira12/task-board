package br.com.dio.persistence.converter;

import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.OffsetDateTime;

import static java.time.ZoneOffset.UTC;
import static java.util.Objects.nonNull;
import static lombok.AccessLevel.PRIVATE;

//Utiliza o fuso horário UTC para garantir consistência temporal.
@NoArgsConstructor(access = PRIVATE) // Impede instanciação da classe utilitária
public final class OffsetDateTimeConverter {

    /**
     * Converte um Timestamp para OffsetDateTime usando fuso horário UTC.
     *
     */
    public static OffsetDateTime toOffsetDateTime(final Timestamp value) {
        return nonNull(value) ? OffsetDateTime.ofInstant(value.toInstant(), UTC) : null;
    }

    public static Timestamp toTimestamp(final OffsetDateTime value) {
        return nonNull(value) ? Timestamp.valueOf(value.atZoneSameInstant(UTC).toLocalDateTime()) : null;
    }

}

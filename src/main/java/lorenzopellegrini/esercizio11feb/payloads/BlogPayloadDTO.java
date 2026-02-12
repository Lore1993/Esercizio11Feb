package lorenzopellegrini.esercizio11feb.payloads;

import jakarta.validation.constraints.*;

public record BlogPayloadDTO(

        @NotEmpty(message = "La categoria è obbligatoria")
        @Size(min = 3, max = 50, message = "La categoria deve essere tra 3 e 50 caratteri")
        String categoria,

        @NotEmpty(message = "Il titolo è obbligatorio")
        @Size(min = 5, max = 200, message = "Il titolo deve essere tra 5 e 200 caratteri")
        String titolo,

        // La cover sarà gestita con upload separato, quindi può essere vuota
        String cover,

        @NotEmpty(message = "Il contenuto è obbligatorio")
        @Size(min = 20, message = "Il contenuto deve essere almeno 20 caratteri")
        String contenuto,

        @Min(value = 1, message = "Il tempo di lettura deve essere almeno 1 minuto")
        @Max(value = 500, message = "Il tempo di lettura non può superare 500 minuti")
        int tempoDiLettura,

        @NotNull(message = "L'ID dell'autore è obbligatorio")
        @Positive(message = "L'ID dell'autore deve essere positivo")
        Long authorId
) {
    // I record generano automaticamente:
    // - costruttore
    // - getter (categoria(), titolo(), ecc.)
    // - equals(), hashCode(), toString()
}
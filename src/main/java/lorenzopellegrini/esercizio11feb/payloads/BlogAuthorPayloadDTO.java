package lorenzopellegrini.esercizio11feb.payloads;

import jakarta.validation.constraints.*;

public record BlogAuthorPayloadDTO(

        @NotEmpty(message = "Il nome è obbligatorio")
        @Size(min = 2, max = 20, message = "Il nome deve essere tra 2 e 50 caratteri")
        String nome,

        @NotEmpty(message = "Il cognome è obbligatorio")
        @Size(min = 2, max = 20, message = "Il cognome deve essere tra 2 e 50 caratteri")
        String cognome,

        String avatar, // Può essere vuoto, verrà generato automaticamente

        @NotEmpty(message = "L'email è obbligatoria")
        @Email(message = "Formato email non valido")
        String email,

        @Min(value = 1, message = "Il tempo di lettura deve essere almeno 1 minuto")
        @Max(value = 100, message = "Il tempo di lettura non può superare 100 minuti")
        int tempoDiLettura
) {
}
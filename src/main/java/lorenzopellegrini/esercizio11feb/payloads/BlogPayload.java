package lorenzopellegrini.esercizio11feb.payloads;

import lombok.Getter;
import lombok.Setter;
import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;

@Getter
@Setter
public class BlogPayload {
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoDiLettura;
    private BlogAuthor author;
}

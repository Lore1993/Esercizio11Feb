package lorenzopellegrini.esercizio11feb.payloads;

import lombok.Getter;
import lombok.Setter;
import lorenzopellegrini.esercizio11feb.entities.Blog;

import java.util.List;

@Getter
@Setter
public class BlogAuthorPayload {
    private String nome;
    private String cognome;
    private String avatar;
    private String email;
    private int tempoDiLettura;
    private List<Blog> blogs;
}

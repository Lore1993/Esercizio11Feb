package lorenzopellegrini.esercizio11feb.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BlogAuthor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String cognome;
    private String avatar;
    private String email;
    private int tempoDiLettura;
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Blog> blogs = new ArrayList<>();

    public BlogAuthor(List<Blog> blogs, String nome, String cognome, String avatar, String email, int tempoDiLettura) {
        this.nome = nome;
        this.cognome = cognome;
        this.avatar = avatar;
        this.email = email;
        this.tempoDiLettura = tempoDiLettura;
        this.blogs = blogs;

    }

}

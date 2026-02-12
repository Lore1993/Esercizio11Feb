package lorenzopellegrini.esercizio11feb.services;

import lorenzopellegrini.esercizio11feb.ecxeptions.NotFoundException;
import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import lorenzopellegrini.esercizio11feb.payloads.BlogAuthorPayloadDTO;
import lorenzopellegrini.esercizio11feb.repositories.BlogAuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogAuthorService {

    @Autowired
    private BlogAuthorRepository blogAuthorRepository;

    public List<BlogAuthor> findAll() {
        return blogAuthorRepository.findAll();
    }

    public BlogAuthor findById(long id) {
        return blogAuthorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Autore con id " + id + " non trovato"));
    }

    public BlogAuthor save(BlogAuthorPayloadDTO payload) {
        BlogAuthor newAuthor = new BlogAuthor();
        newAuthor.setNome(payload.nome());
        newAuthor.setCognome(payload.cognome());

        // Se non viene fornito un avatar, ne generiamo uno automaticamente
        String avatarUrl = payload.avatar();
        if (avatarUrl == null || avatarUrl.isEmpty()) {
            avatarUrl = "https://ui-avatars.com/api/?name=" +
                    payload.nome() + "+" + payload.cognome();
        }
        newAuthor.setAvatar(avatarUrl);

        newAuthor.setEmail(payload.email());
        newAuthor.setTempoDiLettura(payload.tempoDiLettura());

        return blogAuthorRepository.save(newAuthor);
    }

    public BlogAuthor update(long id, BlogAuthorPayloadDTO payload) {
        BlogAuthor found = this.findById(id);

        found.setNome(payload.nome());
        found.setCognome(payload.cognome());

        String avatarUrl = payload.avatar();
        if (avatarUrl == null || avatarUrl.isEmpty()) {
            avatarUrl = "https://ui-avatars.com/api/?name=" +
                    payload.nome() + "+" + payload.cognome();
        }
        found.setAvatar(avatarUrl);

        found.setEmail(payload.email());
        found.setTempoDiLettura(payload.tempoDiLettura());

        return blogAuthorRepository.save(found);
    }

    public void delete(long id) {
        BlogAuthor found = this.findById(id);
        blogAuthorRepository.delete(found);
    }
}
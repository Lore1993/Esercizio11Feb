package lorenzopellegrini.esercizio11feb.services;

import lorenzopellegrini.esercizio11feb.ecxeptions.NotFoundException;
import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import lorenzopellegrini.esercizio11feb.payloads.BlogAuthorPayload;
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
                .orElseThrow(() -> new NotFoundException(id));
    }

    public BlogAuthor save(BlogAuthorPayload payload) {
        BlogAuthor newAuthor = new BlogAuthor();
        newAuthor.setNome(payload.getNome());
        newAuthor.setCognome(payload.getCognome());
        newAuthor.setAvatar(payload.getAvatar());
        newAuthor.setEmail(payload.getEmail());
        newAuthor.setTempoDiLettura(payload.getTempoDiLettura());

        return blogAuthorRepository.save(newAuthor);
    }

    public BlogAuthor update(long id, BlogAuthorPayload payload) {
        BlogAuthor found = this.findById(id);

        found.setNome(payload.getNome());
        found.setCognome(payload.getCognome());
        found.setAvatar(payload.getAvatar());
        found.setEmail(payload.getEmail());
        found.setTempoDiLettura(payload.getTempoDiLettura());

        return blogAuthorRepository.save(found);
    }

    public void delete(long id) {
        BlogAuthor found = this.findById(id);
        blogAuthorRepository.delete(found);
    }
}
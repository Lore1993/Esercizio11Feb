package lorenzopellegrini.esercizio11feb.services;

import lorenzopellegrini.esercizio11feb.ecxeptions.NotFoundException;
import lorenzopellegrini.esercizio11feb.entities.Blog;
import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import lorenzopellegrini.esercizio11feb.payloads.BlogPayload;
import lorenzopellegrini.esercizio11feb.repositories.BlogAuthorRepository;
import lorenzopellegrini.esercizio11feb.repositories.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private BlogAuthorRepository blogAuthorRepository;

    public List<Blog> findAll() {
        return blogRepository.findAll();
    }

    public Blog findById(long id) {
        return blogRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Blog save(BlogPayload payload) {
        BlogAuthor author = blogAuthorRepository.findById(payload.getAuthor().getId())
                .orElseThrow(() -> new NotFoundException(payload.getAuthor().getId()));
        Blog newBlog = new Blog(
                payload.getCategoria(),
                author,
                payload.getTitolo(),
                payload.getCover(),
                payload.getContenuto(),
                payload.getTempoDiLettura()
        );
        return blogRepository.save(newBlog);
    }

    public Blog update(long id, BlogPayload payload) {
        Blog found = this.findById(id);

        // Cerco il nuovo autore (se l'ID è cambiato)
        BlogAuthor author = blogAuthorRepository.findById(payload.getAuthor().getId())
                .orElseThrow(() -> new NotFoundException(payload.getAuthor().getId()));

        
        found.setCategoria(payload.getCategoria());
        found.setTitolo(payload.getTitolo());
        found.setCover(payload.getCover());
        found.setContenuto(payload.getContenuto());
        found.setTempoDiLettura(payload.getTempoDiLettura());
        found.setAuthor(author);

        return blogRepository.save(found);
    }

    // DELETE
    public void delete(long id) {
        Blog found = this.findById(id);
        blogRepository.delete(found);
    }

}
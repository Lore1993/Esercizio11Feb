package lorenzopellegrini.esercizio11feb.services;

import lorenzopellegrini.esercizio11feb.ecxeptions.NotFoundException;
import lorenzopellegrini.esercizio11feb.entities.Blog;
import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import lorenzopellegrini.esercizio11feb.payloads.BlogPayloadDTO;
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
        return blogRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Blog con id " + id + " non trovato"));
    }

    // ⚠️ Modificato: usa BlogPayloadDTO invece di BlogPayload
    public Blog save(BlogPayloadDTO payload) {
        BlogAuthor author = blogAuthorRepository.findById(payload.authorId())
                .orElseThrow(() -> new NotFoundException("Autore con id " + payload.authorId() + " non trovato"));

        Blog newBlog = new Blog(
                payload.categoria(),
                author,
                payload.titolo(),
                payload.cover(),
                payload.contenuto(),
                payload.tempoDiLettura()
        );

        return blogRepository.save(newBlog);
    }

    public Blog update(long id, BlogPayloadDTO payload) {
        Blog found = this.findById(id);

        BlogAuthor author = blogAuthorRepository.findById(payload.authorId())
                .orElseThrow(() -> new NotFoundException("Autore con id " + payload.authorId() + " non trovato"));

        found.setCategoria(payload.categoria());
        found.setTitolo(payload.titolo());
        if (payload.cover() != null && !payload.cover().isEmpty()) {
            found.setCover(payload.cover());
        }
        found.setContenuto(payload.contenuto());
        found.setTempoDiLettura(payload.tempoDiLettura());
        found.setAuthor(author);

        return blogRepository.save(found);
    }

    // NUOVO: Metodo per aggiornare solo la cover
    public Blog updateCover(long id, String coverUrl) {
        Blog found = this.findById(id);
        found.setCover(coverUrl);
        return blogRepository.save(found);
    }

    public void delete(long id) {
        Blog found = this.findById(id);
        blogRepository.delete(found);
    }
}
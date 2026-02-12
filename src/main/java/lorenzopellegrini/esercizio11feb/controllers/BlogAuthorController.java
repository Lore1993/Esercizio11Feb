package lorenzopellegrini.esercizio11feb.controllers;

import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import lorenzopellegrini.esercizio11feb.payloads.BlogAuthorPayloadDTO;
import lorenzopellegrini.esercizio11feb.services.BlogAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class BlogAuthorController {

    @Autowired
    private BlogAuthorService blogAuthorService;

    @GetMapping
    public List<BlogAuthor> getAll() {
        return blogAuthorService.findAll();
    }

    @GetMapping("/{id}")
    public BlogAuthor getById(@PathVariable long id) {
        return blogAuthorService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogAuthor create(@RequestBody @Validated BlogAuthorPayloadDTO payload) {
        return blogAuthorService.save(payload);
    }

    @PutMapping("/{id}")
    public BlogAuthor update(@PathVariable long id, @RequestBody @Validated BlogAuthorPayloadDTO payload) {
        return blogAuthorService.update(id, payload);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        blogAuthorService.delete(id);
    }
}
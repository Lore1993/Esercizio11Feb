package lorenzopellegrini.esercizio11feb.controllers;

import lorenzopellegrini.esercizio11feb.entities.Blog;
import lorenzopellegrini.esercizio11feb.payloads.BlogPayload;
import lorenzopellegrini.esercizio11feb.services.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogController {

    @Autowired
    private BlogService blogService;

    // GET /blogPosts
    @GetMapping
    public List<Blog> getAll() {
        return blogService.findAll();
    }

    // GET /blogPosts/123
    @GetMapping("/{id}")
    public Blog getById(@PathVariable long id) {
        return blogService.findById(id);
    }

    // POST /blogPosts
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public Blog create(@RequestBody BlogPayload payload) {
        return blogService.save(payload);
    }

    // PUT /blogPosts/123
    @PutMapping("/{id}")
    public Blog update(@PathVariable long id, @RequestBody BlogPayload payload) {
        return blogService.update(id, payload);
    }

    // DELETE /blogPosts/123
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void delete(@PathVariable long id) {
        blogService.delete(id);
    }
}
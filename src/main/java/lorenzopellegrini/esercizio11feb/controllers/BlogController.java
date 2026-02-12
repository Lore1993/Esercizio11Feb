package lorenzopellegrini.esercizio11feb.controllers;

import lorenzopellegrini.esercizio11feb.entities.Blog;
import lorenzopellegrini.esercizio11feb.payloads.BlogPayloadDTO;
import lorenzopellegrini.esercizio11feb.services.BlogService;
import lorenzopellegrini.esercizio11feb.services.CloudinaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @Autowired
    private CloudinaryService cloudinaryService;

    @GetMapping
    public List<Blog> getAll() {
        return blogService.findAll();
    }

    @GetMapping("/{id}")
    public Blog getById(@PathVariable long id) {
        return blogService.findById(id);
    }

    // ⚠️ IMPORTANTE: @Validated attiva la validazione!
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Blog create(@RequestBody @Validated BlogPayloadDTO payload) {
        return blogService.save(payload);
    }

    @PutMapping("/{id}")
    public Blog update(@PathVariable long id, @RequestBody @Validated BlogPayloadDTO payload) {
        return blogService.update(id, payload);
    }

    // NUOVO: Endpoint per upload cover
    @PatchMapping("/{id}/cover")
    public Blog uploadCover(
            @PathVariable long id,
            @RequestParam("cover") MultipartFile file
    ) throws IOException {

        // 1. Carica l'immagine su Cloudinary
        String coverUrl = cloudinaryService.uploadImage(file);

        // 2. Aggiorna il blog con il nuovo URL
        return blogService.updateCover(id, coverUrl);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        blogService.delete(id);
    }
}
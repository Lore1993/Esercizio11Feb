package lorenzopellegrini.esercizio11feb.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    /**
     * Carica un'immagine su Cloudinary e ritorna l'URL pubblico
     *
     * @param file - il file immagine da caricare
     * @return URL pubblico dell'immagine caricata
     * @throws IOException se il caricamento fallisce
     */
    public String uploadImage(MultipartFile file) throws IOException {

        // Verifica che il file non sia vuoto
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Il file è vuoto");
        }

        // Carica su Cloudinary nella cartella "blog_covers"
        var uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap(
                        "folder", "blog_covers",           // Cartella su Cloudinary
                        "resource_type", "image"            // Tipo risorsa
                )
        );

        // Estrae l'URL pubblico dal risultato
        return (String) uploadResult.get("url");
    }
}
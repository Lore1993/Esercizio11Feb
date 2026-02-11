package lorenzopellegrini.esercizio11feb.repositories;

import lorenzopellegrini.esercizio11feb.entities.BlogAuthor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogAuthorRepository extends JpaRepository<BlogAuthor, Long> {
}
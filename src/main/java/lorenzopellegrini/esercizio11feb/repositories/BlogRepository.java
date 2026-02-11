package lorenzopellegrini.esercizio11feb.repositories;

import lorenzopellegrini.esercizio11feb.entities.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    // JpaRepository<EntityClass, IDType>
}
package saltware.realworld.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saltware.realworld.domain.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
    Tag findByName(String name);
}

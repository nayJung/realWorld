package saltware.realworld.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saltware.realworld.domain.entity.TagList;
import saltware.realworld.domain.entity.TagListId;

public interface TagListRepository extends JpaRepository<TagList, TagListId> {

}

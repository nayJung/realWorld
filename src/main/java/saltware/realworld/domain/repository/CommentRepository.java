package saltware.realworld.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saltware.realworld.domain.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    Comment findByArticleId(Long articleId);

    Comment findByArticleIdAndId(Long articleId, Long id);

    void deleteByArticleIdAndId(Long articleId, Long id);
}

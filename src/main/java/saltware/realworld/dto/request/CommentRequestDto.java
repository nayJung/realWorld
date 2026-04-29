package saltware.realworld.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import saltware.realworld.domain.entity.Comment;

@NoArgsConstructor
@Getter
public class CommentRequestDto {
    private String body;

    public Comment toEntity(Long articleId, Long authorId) {
        return Comment.builder()
                .body(this.body)
                .articleId(articleId)
                .authorId(authorId)
                .build();
    }
}

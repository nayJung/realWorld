package saltware.realworld.dto.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import saltware.realworld.domain.entity.Article;

import java.sql.Timestamp;

@Getter
@AllArgsConstructor //BeanPropertyRowMapper 생성자를 통해 값 주입 -> (access = AccessLevel.PRIVATE) 제거
@NoArgsConstructor //BeanPropertyRowMapper에서 리플렉션을 이용해서 기본 생성자 호출
public class ArticleResponseDto {

    private String title;
    private String slug;
    private String description;
    private String body;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public static ArticleResponseDto of(Article article){
        return new ArticleResponseDto(article.getTitle(), article.getSlug(), article.getDescription(), article.getBody(), article.getCreatedAt(), article.getUpdatedAt());
    }

}

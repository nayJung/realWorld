package saltware.realworld.dto.response;

import lombok.*;
import saltware.realworld.domain.entity.Article;
import saltware.realworld.domain.entity.User;

import java.sql.Timestamp;
import java.util.List;

@Getter
@AllArgsConstructor //BeanPropertyRowMapper 생성자를 통해 값 주입 -> (access = AccessLevel.PRIVATE) 제거
@NoArgsConstructor //BeanPropertyRowMapper에서 리플렉션을 이용해서 기본 생성자 호출
public class SingleArticleDto {

    private String title;
    private String slug;
    private String description;
    private String body;
    private List<String> tagList;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private boolean favorited;
    private long favoritesCount;
    private ProfileResponseDto author;

    public SingleArticleDto(String title, String slug, String description, String body, String tagList, Timestamp createdAt, Timestamp updatedAt, String username, String bio, String image, boolean following) {
        this.title = title;
        this.slug = slug;
        this.description = description;
        this.body = body;
        this.tagList = tagList != null ? List.of(tagList.split(", ")) : List.of();
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.author = new ProfileResponseDto(username, bio, image, null, following);
    }

    public static SingleArticleDto of(Article article, String tagList, User profile, boolean following){
        return new SingleArticleDto(article.getTitle(), article.getSlug(), article.getDescription(), article.getBody(), tagList, article.getCreatedAt(), article.getUpdatedAt(), profile.getUsername(), profile.getBio(), profile.getImage(), following);
    }
}

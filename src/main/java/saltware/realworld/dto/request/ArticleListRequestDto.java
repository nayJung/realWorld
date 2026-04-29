package saltware.realworld.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ArticleListRequestDto {
    private String tag;
    private String author;
    private String favorited;
    private int limit = 20;
    private int offset = 0;
}

package saltware.realworld.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ArticleListResponseDto {
    private List<SingleArticleDto> articles;
    private long articlesCount;
}

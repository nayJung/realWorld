package saltware.realworld.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Getter
public class ArticleRequestDto {
    private String title;
    private String slug;
    private String description;
    private String body;
    private List<String> tagList;
}
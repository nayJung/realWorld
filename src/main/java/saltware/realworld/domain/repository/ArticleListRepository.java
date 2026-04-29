package saltware.realworld.domain.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import saltware.realworld.domain.entity.User;
import saltware.realworld.dto.request.ArticleListRequestDto;
import saltware.realworld.dto.response.ArticleResponseDto;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class ArticleListRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final UserRepository userRepository;

    public List<ArticleResponseDto> getArticleList(ArticleListRequestDto requestDto) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT a.title AS title, " +
                "  a.slug AS slug, " +
                "  a.description AS description, " +
                "  a.body AS body, " +
                "  a.created_at AS createdAt, " +
                "  a.updated_at AS updatedAt FROM articles a ");

        Map<String, Object> params = new HashMap<>();

        if (requestDto.getTag() != null) {
            sql.append("JOIN tag_list l ON l.article_id = a.id ");
            sql.append("JOIN tag t ON t.id = l.tag_id ");
        }

        sql.append("WHERE 1=1 ");

        if (requestDto.getAuthor() != null) {
            User user = userRepository.findByUsername(requestDto.getAuthor());
            if (user == null) {
                return Collections.emptyList();
            }
            sql.append("AND a.author_id = :authorId ");
            params.put("authorId", user.getId());
        }

        if (requestDto.getTag() != null) {
            sql.append("AND t.name = :tagName ");
            params.put("tagName", requestDto.getTag());
        }

        sql.append("ORDER BY a.created_at DESC ");
        sql.append("LIMIT :limit ");
        params.put("limit", requestDto.getLimit());
        sql.append("OFFSET :offset ");
        params.put("offset", requestDto.getOffset());

        return jdbcTemplate.query(sql.toString(), params, new ArticleRowMapper());
    }
}
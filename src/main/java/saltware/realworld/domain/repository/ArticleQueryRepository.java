package saltware.realworld.domain.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import saltware.realworld.domain.entity.User;
import saltware.realworld.dto.request.ArticleListRequestDto;
import saltware.realworld.dto.response.SingleArticleDto;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class ArticleQueryRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final UserRepository userRepository;

    public List<SingleArticleDto> getArticleList(User currentUser, ArticleListRequestDto requestDto) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder sql = new StringBuilder();

        sql.append("SELECT a.title, a.slug, a.description, a.body, a.created_at AS createdAt, a.updated_at AS updatedAt, " +
                "u.username, u.bio, u.image, CASE WHEN f.id IS NOT NULL THEN 'true' ELSE 'false' END AS following, " +
                "STRING_AGG(t.name, ', ') AS tag_list " +
                "FROM articles a " +
                "JOIN users u ON u.id = a.author_id " +
                "LEFT JOIN follow f ON f.follower_id = :userId and f.followed_id = a.author_id ");
        params.put("userId", currentUser != null ? currentUser.getId() : 0);

        if (requestDto.getTag() != null) {
            sql.append("JOIN tag_list l ON l.article_id = a.id ");
            sql.append("JOIN tag t ON t.id = l.tag_id ");
        }else{
            sql.append("LEFT JOIN tag_list l ON l.article_id = a.id ");
            sql.append("LEFT JOIN tag t ON t.id = l.tag_id ");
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

        sql.append("GROUP BY a.id ");
        sql.append("ORDER BY a.created_at DESC ");
        sql.append("LIMIT :limit ");
        params.put("limit", requestDto.getLimit());
        sql.append("OFFSET :offset ");
        params.put("offset", requestDto.getOffset());
        return jdbcTemplate.query(sql.toString(), params, new ArticleRowMapper());
    }

    public List<SingleArticleDto> getArticleFeed(User currentUser, ArticleListRequestDto requestDto) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder sql = new StringBuilder();

        sql.append("SELECT a.title, a.slug, a.description, a.body, a.created_at AS createdAt, a.updated_at AS updatedAt, " +
                "u.username, u.bio, u.image, 'true' AS following, " +
                "STRING_AGG(t.name, ', ') AS tag_list " +
                "FROM articles a " +
                "JOIN users u ON u.id = a.author_id " +
                "JOIN follow f ON f.follower_id = :userId and f.followed_id = a.author_id " +
                "LEFT JOIN tag_list l ON l.article_id = a.id " +
                "LEFT JOIN tag t ON t.id = l.tag_id ");
        params.put("userId", currentUser.getId());

        sql.append("GROUP BY a.id ");
        sql.append("ORDER BY a.created_at DESC ");
        sql.append("LIMIT :limit ");
        params.put("limit", requestDto.getLimit());
        sql.append("OFFSET :offset ");
        params.put("offset", requestDto.getOffset());
        return jdbcTemplate.query(sql.toString(), params, new ArticleRowMapper());
    }

    public SingleArticleDto getSingleArticle(String slug, User currentUser) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT a.title, a.slug, a.description, a.body, a.created_at AS createdAt, a.updated_at AS updatedAt, " +
                "u.username, u.bio, u.image, CASE WHEN f.id IS NOT NULL THEN 'true' ELSE 'false' END AS following, " +
                "STRING_AGG(t.name, ', ') AS tag_list " +
                "FROM articles a " +
                "JOIN users u ON u.id = a.author_id " +
                "LEFT JOIN follow f ON f.follower_id = :userId and f.followed_id = a.author_id " +
                "LEFT JOIN tag_list l ON l.article_id = a.id " +
                "LEFT JOIN tag t ON t.id = l.tag_id " +
                "WHERE a.slug = :slug " +
                "GROUP BY a.id ";

        params.put("userId", currentUser != null ? currentUser.getId() : 0);
        params.put("slug", slug);
        List<SingleArticleDto> articles = jdbcTemplate.query(sql, params, new ArticleRowMapper());
        return (!articles.isEmpty()) ? articles.get(0) : null;
    }
}
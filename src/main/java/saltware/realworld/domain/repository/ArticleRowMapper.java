package saltware.realworld.domain.repository;

import org.springframework.jdbc.core.RowMapper;
import saltware.realworld.dto.response.SingleArticleDto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ArticleRowMapper implements RowMapper<SingleArticleDto> {
    @Override
    public SingleArticleDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new SingleArticleDto(
                rs.getString("title"),
                rs.getString("slug"),
                rs.getString("description"),
                rs.getString("body"),
                rs.getString("tag_list"),
                rs.getTimestamp("created_at"),
                rs.getTimestamp("updated_at"),
                rs.getString("username"),
                rs.getString("bio"),
                rs.getString("image"),
                rs.getBoolean("following")
        );
    }
}
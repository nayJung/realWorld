package saltware.realworld.domain.repository;

import org.springframework.jdbc.core.RowMapper;
import saltware.realworld.dto.response.SingleArticleDto;
import saltware.realworld.dto.response.SingleCommentDto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CommentRowMapper implements RowMapper<SingleCommentDto> {
    @Override
    public SingleCommentDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new SingleCommentDto(
                rs.getString("id"),
                rs.getString("body"),
                rs.getTimestamp("created_at"),
                rs.getTimestamp("updated_at"),
                rs.getString("username"),
                rs.getString("bio"),
                rs.getString("image"),
                rs.getBoolean("following")
        );
    }
}
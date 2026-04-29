package saltware.realworld.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import saltware.realworld.domain.entity.Comment;
import saltware.realworld.domain.entity.User;

import java.sql.Timestamp;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class SingleCommentDto {

    private String id;
    private String body;
    private ProfileResponseDto author;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public SingleCommentDto(String id, String body, Timestamp createdAt, Timestamp updatedAt, String username, String bio, String image, boolean following) {
        this.id = id;
        this.body = body;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.author = new ProfileResponseDto(username, null, bio, image, following);
    }

    public static SingleCommentDto of(Comment comment, User profile, boolean following){
        return new SingleCommentDto(String.valueOf(comment.getId()), comment.getBody(), comment.getCreatedAt(), comment.getUpdatedAt(),
                profile.getUsername(), profile.getBio(), profile.getImage(), following);
    }
}

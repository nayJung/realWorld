package saltware.realworld.dto.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import saltware.realworld.domain.entity.User;

@Getter
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class ProfileResponseDto {
    private String username;
    private String email;
    private String bio;
    private String image;
    private boolean following;

    public static ProfileResponseDto of(User user, boolean following) {
        return new ProfileResponseDto(user.getUsername(), user.getEmail(), user.getBio(), user.getImage(), following);
    }
}

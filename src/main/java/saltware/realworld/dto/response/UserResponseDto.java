package saltware.realworld.dto.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import saltware.realworld.domain.entity.User;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UserResponseDto {
    private String username;
    private String email;
    private String bio;
    private String image;
    private String token;

    public static UserResponseDto of(User user){
        return new UserResponseDto(
                user.getUsername(),
                user.getEmail(),
                user.getBio(),
                user.getImage(),
                null
        );
    }

    public static UserResponseDto withToken(User user, String token){
        return new UserResponseDto(
                user.getUsername(),
                user.getEmail(),
                user.getBio(),
                user.getImage(),
                token
        );
    }
}

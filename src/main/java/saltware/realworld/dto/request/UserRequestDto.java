package saltware.realworld.dto.request;

import lombok.NoArgsConstructor;
import lombok.Getter;

@NoArgsConstructor
@Getter
public class UserRequestDto {
    private String username;
    private String email;
    private String password;
    private String bio;
    private String image;
}

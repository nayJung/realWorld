package saltware.realworld.dto.request;

import lombok.NoArgsConstructor;
import lombok.Getter;

@NoArgsConstructor
@Getter
public class LoginRequestDto {
    private String email;
    private String password;
}

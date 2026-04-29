package saltware.realworld.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import saltware.realworld.config.JwtUtil;
import saltware.realworld.domain.entity.Follow;
import saltware.realworld.domain.entity.User;
import saltware.realworld.domain.repository.FollowRepository;
import saltware.realworld.domain.repository.UserRepository;
import saltware.realworld.dto.request.LoginRequestDto;
import saltware.realworld.dto.request.UserRequestDto;
import saltware.realworld.dto.response.ProfileResponseDto;
import saltware.realworld.dto.response.UserResponseDto;
import saltware.realworld.exception.UserException;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public UserResponseDto register(Map<String, UserRequestDto> requestMap){
        UserRequestDto requestDto = requestMap.get("user");

        if(userRepository.findByUsername(requestDto.getUsername()) != null){
            throw new UserException("The name is already taken");
        }

        if(userRepository.findByEmail(requestDto.getEmail()) != null){
            throw new UserException("The email is already taken");
        }

        User user = User.builder()
                .username(requestDto.getUsername())
                .email(requestDto.getEmail())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .bio(requestDto.getBio())
                .image(requestDto.getImage())
                .build();

        return UserResponseDto.of(userRepository.save(user));
    }

    public UserResponseDto login(Map<String, LoginRequestDto> requestMap) {
        LoginRequestDto requestDto = requestMap.get("user");

        User userInfo = userRepository.findByEmail(requestDto.getEmail());
        if(userInfo == null || !passwordEncoder.matches(requestDto.getPassword(), userInfo.getPassword())){
            throw new UserException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(requestDto.getEmail());
        return UserResponseDto.withToken(userInfo, token);
    }

    public UserResponseDto getCurrentUser(String token) {
        User currentUser = getUserFromToken(token);
        return UserResponseDto.of(currentUser);
    }

    @Transactional
    public UserResponseDto updateCurrentUser(Map<String, UserRequestDto> requestMap, String token) {
        UserRequestDto requestDto = requestMap.get("user");
        User currentUser = getUserFromToken(token);

        currentUser.changeUserInfo(
                Optional.ofNullable(requestDto.getUsername()).orElse(currentUser.getUsername()),
                Optional.ofNullable(requestDto.getPassword()).map(passwordEncoder::encode).orElse(currentUser.getPassword()),
                Optional.ofNullable(requestDto.getBio()).orElse(currentUser.getBio()),
                Optional.ofNullable(requestDto.getImage()).orElse(currentUser.getImage())
        );

        String newToken = jwtUtil.generateToken(requestDto.getEmail());
        return UserResponseDto.withToken(currentUser, newToken);
    }

    public ProfileResponseDto followUser(String username, String token) {
        User currentUser = getUserFromToken(token);

        User followedUser = userRepository.findByUsername(username);
        if(followedUser == null){
            throw new UserException("User not found");
        }

        Follow follow = Follow.builder()
                .followerId(currentUser.getId())
                .followedId(followedUser.getId())
                .build();
        followRepository.save(follow);
        return ProfileResponseDto.of(followedUser, true);
    }

    @Transactional
    public ProfileResponseDto unfollowUser(String username, String token) {
        User currentUser = getUserFromToken(token);

        User profileUser = userRepository.findByUsername(username);
        if(profileUser == null){
            throw new UserException("User not found");
        }

        followRepository.deleteByFollowerIdAndFollowedId(currentUser.getId(), profileUser.getId());

        boolean following = false;
        Follow followingChk = followRepository.findByFollowerIdAndFollowedId(currentUser.getId(), profileUser.getId());
        if(followingChk != null){
            following = true;
        }

        return ProfileResponseDto.of(profileUser, following);
    }

    public ProfileResponseDto getProfile(String username, String token) {
        User currentUserInfo = getUserFromToken(token);

        User profileOwner = userRepository.findByUsername(username);
        if(profileOwner == null){
            throw new UserException("User not found");
        }

        boolean following = false;
        Follow follow = followRepository.findByFollowerIdAndFollowedId(currentUserInfo.getId(), profileOwner.getId());
        if(follow != null){
            following = true;
        }

        return ProfileResponseDto.of(profileOwner, following);
    }

    private User getUserFromToken(String token){
        if (!jwtUtil.isTokenValid(token)) {
            throw new UserException("Invalid or expired token");
        }

        String userEmail = jwtUtil.extractEmail(token);
        User user = userRepository.findByEmail(userEmail);
        if (user == null) {
            throw new UserException("Authentication required");
        }
        return user;
    }
}
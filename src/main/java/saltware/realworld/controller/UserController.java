package saltware.realworld.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import saltware.realworld.dto.request.LoginRequestDto;
import saltware.realworld.dto.request.UserRequestDto;
import saltware.realworld.dto.response.ProfileResponseDto;
import saltware.realworld.dto.response.UserResponseDto;
import saltware.realworld.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/users")
    public ResponseEntity<UserResponseDto> register(@RequestBody Map<String, UserRequestDto> requestMap) {
        UserResponseDto responseDto = service.register(requestMap);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/users/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody Map<String, LoginRequestDto> requestMap) {
        UserResponseDto responseDto = service.login(requestMap);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/user")
    public ResponseEntity<UserResponseDto> getCurrentUser(@RequestHeader String token) {
        UserResponseDto responseDto = service.getCurrentUser(token);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/user")
    public ResponseEntity<UserResponseDto> updateCurrentUser(@RequestBody Map<String, UserRequestDto> requestMap, @RequestHeader("token") String token) {
        UserResponseDto responseDto = service.updateCurrentUser(requestMap, token);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/profiles/{username}/follow")
    public ResponseEntity<ProfileResponseDto> followUser(@PathVariable("username") String username, @RequestHeader("token") String token) {
        ProfileResponseDto responseDto = service.followUser(username, token);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/profiles/{username}")
    public ResponseEntity<ProfileResponseDto> getProfile(@PathVariable("username") String username, @RequestHeader("token") String token) { // @RequestParam: 쿼리 파라미터를 받을 때 사용
        ProfileResponseDto responseDto = service.getProfile(username, token);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/profiles/{username}/follow")
    public ResponseEntity<ProfileResponseDto> unfollowUser(@PathVariable("username") String username, @RequestHeader("token") String token) { // @RequestParam: 쿼리 파라미터를 받을 때 사용
        ProfileResponseDto responseDto = service.unfollowUser(username, token);
        return ResponseEntity.ok(responseDto);
    }

}
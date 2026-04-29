package saltware.realworld.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import saltware.realworld.dto.request.ArticleListRequestDto;
import saltware.realworld.dto.request.ArticleRequestDto;
import saltware.realworld.dto.response.ArticleListResponseDto;
import saltware.realworld.dto.response.SingleArticleResponseDto;
import saltware.realworld.service.ArticleService;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService service;

    @PostMapping("/articles")
    ResponseEntity<SingleArticleResponseDto> createArticle(@RequestHeader String token, @RequestBody Map<String, ArticleRequestDto> requestMap){
        return ResponseEntity.ok(service.createArticle(requestMap, token));
    }

    @GetMapping("/articles/{slug}")
    ResponseEntity<SingleArticleResponseDto> getArticle(@PathVariable("slug") String slug, @RequestHeader(value = "token", required = false) String token){
        return ResponseEntity.ok(service.getArticle(slug, token));
    }

    @PostMapping("/articles/{slug}")
    ResponseEntity<SingleArticleResponseDto> updateArticle(@PathVariable("slug") String slug, @RequestHeader String token,
                                                  @RequestBody Map<String, ArticleRequestDto> requestMap){
        return ResponseEntity.ok(service.updateArticle(slug, token, requestMap));
    }

    @GetMapping("/articles")
    ResponseEntity<ArticleListResponseDto> getArticleList(@RequestHeader(value = "token", required = false) String token,
                                                         @ModelAttribute ArticleListRequestDto requestDto){
        return ResponseEntity.ok(service.getArticleList(token, requestDto));
    }

    @GetMapping("/articles/feed")
    ResponseEntity<ArticleListResponseDto> getArticleFeed(@RequestHeader String token, @ModelAttribute ArticleListRequestDto requestDto){
        return ResponseEntity.ok(service.getArticleFeed(token, requestDto));
    }

}

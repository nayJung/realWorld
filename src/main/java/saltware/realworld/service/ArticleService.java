package saltware.realworld.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import saltware.realworld.config.JwtUtil;
import saltware.realworld.domain.entity.*;
import saltware.realworld.domain.repository.*;
import saltware.realworld.dto.request.ArticleListRequestDto;
import saltware.realworld.dto.request.ArticleRequestDto;
import saltware.realworld.dto.response.ArticleListResponseDto;
import saltware.realworld.dto.response.SingleArticleDto;
import saltware.realworld.dto.response.SingleArticleResponseDto;
import saltware.realworld.exception.ArticleException;
import saltware.realworld.exception.UserException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final UserRepository userRepository;
    private final ArticleRepository articleRepository;
    private final TagListRepository tagListRepository;
    private final TagRepository tagRepository;
    private final ArticleQueryRepository articleQueryRepository;
    private final JwtUtil jwtUtil;

    @Transactional
    public SingleArticleResponseDto createArticle(Map<String, ArticleRequestDto> requestDtoMap, String token){
        User currentUser = getRequiredUserFromToken(token);
        ArticleRequestDto requestDto = requestDtoMap.get("article");
        Article findedArticle = articleRepository.findBySlug(requestDto.getSlug());
        if(findedArticle != null){
            throw new ArticleException("The slug is already taken");
        }

        Article article = Article.builder()
                .authorId(currentUser.getId())
                .title(requestDto.getTitle())
                .slug(Optional.ofNullable(requestDto.getTitle())
                        .map(title -> title.replace(" ", "-"))
                        .orElse(""))
                .description(requestDto.getDescription())
                .body(requestDto.getBody())
                .build();

        Article newArticle = articleRepository.save(article);

        List<String> paramTagList = requestDto.getTagList().stream().toList();
        if(!paramTagList.isEmpty()){
            for (String tagName : paramTagList) { // 일단 기본 태그만 사용 가능하다고 가정(사용자가 태그 등록X)
                Tag tag = tagRepository.findByName(tagName);

                if(tag != null) {
                    TagListId id = new TagListId(newArticle.getId(), tag.getId());
                    TagList tagList = TagList.builder().id(id).build();
                    tagListRepository.save(tagList);
                }
            }
        }
        SingleArticleDto articleDto = SingleArticleDto.of(article, String.join(", ", requestDto.getTagList()), currentUser, false);
        return new SingleArticleResponseDto(articleDto);
    }

    public SingleArticleResponseDto getArticle(String slug, String token) {
        User currentUser = getOptionalUserFromToken(token);
        SingleArticleDto articleDto = articleQueryRepository.getSingleArticle(slug, currentUser);
        return new SingleArticleResponseDto(articleDto);
    }

    @Transactional
    public SingleArticleResponseDto updateArticle(String slug, String token, Map<String, ArticleRequestDto> requestMap) {
        User currentUser = getRequiredUserFromToken(token);
        Article article = articleRepository.findBySlug(slug);

        if (article == null) {
            throw new ArticleException("Article not found");
        }

        if (currentUser.getId() != article.getAuthorId()) {
            throw new ArticleException("Edit not permitted");
        }

        ArticleRequestDto requestDto = requestMap.get("article");
        String updatedSlug = Optional.ofNullable(requestDto.getTitle())
                .map(t -> t.replace(" ", "-"))
                .orElse(article.getSlug());

        article.changeArticleInfo(
                Optional.ofNullable(requestDto.getTitle()).orElse(article.getTitle()),
                updatedSlug,
                Optional.ofNullable(requestDto.getDescription()).orElse(article.getDescription()),
                Optional.ofNullable(requestDto.getBody()).orElse(article.getBody())
        );
        articleRepository.flush();

        SingleArticleDto updatedDto = articleQueryRepository.getSingleArticle(updatedSlug, currentUser);
        return new SingleArticleResponseDto(updatedDto);
    }

    public ArticleListResponseDto getArticleList(String token, ArticleListRequestDto requestDto) {
        User currentUser = getOptionalUserFromToken(token);
        List<SingleArticleDto> articles =  articleQueryRepository.getArticleList(currentUser, requestDto);
        return new ArticleListResponseDto(articles, articles.size());
    }

    public ArticleListResponseDto getArticleFeed(String token, ArticleListRequestDto requestDto) {
        User currentUser = getRequiredUserFromToken(token);
        List<SingleArticleDto> articles = articleQueryRepository.getArticleFeed(currentUser, requestDto);
        return new ArticleListResponseDto(articles, articles.size());
    }

    private User getOptionalUserFromToken(String token){
        if (!jwtUtil.isTokenValid(token)) {
            return null;
        }

        String userEmail = jwtUtil.extractEmail(token);
        User user = userRepository.findByEmail(userEmail);
        if (user == null) {
            return null;
        }
        return user;
    }

    private User getRequiredUserFromToken(String token){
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

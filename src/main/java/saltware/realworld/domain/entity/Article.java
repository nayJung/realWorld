package saltware.realworld.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name="articles")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long authorId;

    @Column(nullable = false, length = 50)
    private String title;

    @Column(unique = true, length = 100)
    private String slug;

    @Column(nullable = false, length = 200)
    private String description;

    @Column(nullable = false)
    private String body;

    private Timestamp createdAt;
    private Timestamp updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = Timestamp.valueOf(LocalDateTime.now());
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Timestamp.valueOf(LocalDateTime.now());
    }

    public void changeArticleInfo(String title, String slug, String description, String body){
        this.title = title;
        this.slug = slug;
        this.description = description;
        this.body = body;
    }
}

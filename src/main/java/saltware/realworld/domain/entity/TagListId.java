package saltware.realworld.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class TagListId implements Serializable {
    private Long articleId;
    private Long tagId;
}
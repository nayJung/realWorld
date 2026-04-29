package saltware.realworld.domain.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "tag_list")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagList implements Serializable {

    @EmbeddedId // (게시글_id, 태그_id) 복합키
    private TagListId id;
}

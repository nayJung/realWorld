package saltware.realworld.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import saltware.realworld.domain.entity.Follow;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {
    Follow findByFollowerIdAndFollowedId(Long followerId, Long followedId);
    void deleteByFollowerIdAndFollowedId(Long followerId, Long followedId);
}
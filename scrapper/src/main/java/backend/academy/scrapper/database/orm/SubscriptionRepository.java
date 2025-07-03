package backend.academy.scrapper.database.orm;

import backend.academy.scrapper.database.orm.entity.Subscription;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    boolean existsByUser_TgIdAndLink_Url(Long tgId, String linkUrl);

    void deleteByUser_TgIdAndLink_Url(Long tgId, String linkUrl);

    List<Subscription> findByUser_TgId(Long tgId);

    @Query("SELECT u.tgId FROM Subscription s JOIN s.user u WHERE s.link.id = :linkId")
    List<Long> findTgIdsByUrl(Long linkId);
}

package backend.academy.scrapper.database.orm;

import backend.academy.scrapper.database.orm.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByTgId(Long tgId);

    void deleteByTgId(Long tgId);
}

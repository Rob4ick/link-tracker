package backend.academy.scrapper.database.orm;

import backend.academy.scrapper.database.orm.entity.Link;
import java.time.ZonedDateTime;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<Link, Long> {
    Optional<Link> findByUrl(String url);

    Page<Link> findByLastUpdateBefore(ZonedDateTime lastUpdate, Pageable pageable);
}

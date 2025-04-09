package backend.academy.scrapper.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository {
    void delete(long id);

    void save(long id);
}

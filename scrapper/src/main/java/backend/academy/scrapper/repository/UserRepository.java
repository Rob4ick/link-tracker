package backend.academy.scrapper.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository {
    void delete(Long id);

    void save(Long id);
}

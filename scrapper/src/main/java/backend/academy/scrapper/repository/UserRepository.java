package backend.academy.scrapper.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository {
    void deleteUser(Long id);

    void postUser(Long id);
}

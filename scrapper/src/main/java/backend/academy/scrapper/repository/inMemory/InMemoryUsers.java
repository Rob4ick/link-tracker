package backend.academy.scrapper.repository.inMemory;

import backend.academy.scrapper.repository.UserRepository;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUsers implements UserRepository {
    private final Set<Long> users;

    public InMemoryUsers() {
        users = new HashSet<>();
    }

    @Override
    public void deleteUser(Long id) {
        users.remove(id);
    }

    @Override
    public void postUser(Long id) {
        if (users.contains(id)) {
            throw new IllegalArgumentException("Вы уже зарегестрированны)");
        }
        users.add(id);
    }
}

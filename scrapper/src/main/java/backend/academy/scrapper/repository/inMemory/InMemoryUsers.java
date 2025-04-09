package backend.academy.scrapper.repository.inMemory;

import backend.academy.exceptions.UserAlreadyExistException;
import backend.academy.scrapper.model.User;
import backend.academy.scrapper.repository.UserRepository;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUsers implements UserRepository {
    private final Set<User> users;

    public InMemoryUsers() {
        users = Collections.synchronizedSet(new HashSet<>());
    }

    @Override
    public void delete(long id) {
        users.remove(new User(id));
    }

    @Override
    public void save(long id) {
        if (users.contains(new User(id))) {
            throw new UserAlreadyExistException(id);
        }
        users.add(new User(id));
    }
}

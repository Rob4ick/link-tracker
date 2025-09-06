package backend.academy.scrapper.database.orm;

import backend.academy.exceptions.UserAlreadyExistException;
import backend.academy.scrapper.database.UserService;
import backend.academy.scrapper.database.orm.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrmUserService implements UserService {
    private final UserRepository repository;

    @Override
    @Transactional
    public void save(Long tgId) {
        if (repository.findByTgId(tgId).isEmpty()) {
            repository.save(new User(null, tgId));
        }
        throw new UserAlreadyExistException(tgId);
    }

    @Override
    @Transactional
    public void delete(Long tgId) {
        repository.deleteByTgId(tgId);
    }
}

package backend.academy.scrapper;

import backend.academy.scrapper.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void postUser(Long id) {
        userRepository.postUser(id);
    }

    public void deleteUser(Long id) {
        userRepository.deleteUser(id);
    }
}

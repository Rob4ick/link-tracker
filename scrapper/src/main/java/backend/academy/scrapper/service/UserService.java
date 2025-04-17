package backend.academy.scrapper.service;

import backend.academy.scrapper.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void save(Long id) {
        userRepository.save(id);
    }

    public void delete(Long id) {
        userRepository.delete(id);
    }
}

package backend.academy.exceptions;

import lombok.Getter;

@Getter
public class UserAlreadyExistException extends RuntimeException {
    private final long id ;

    public UserAlreadyExistException(long id) {
        super("Вы уже зарегестрированны)");
        this.id = id;
    }
}

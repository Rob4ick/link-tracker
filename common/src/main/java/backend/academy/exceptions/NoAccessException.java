package backend.academy.exceptions;

public class NoAccessException extends RuntimeException {
    public NoAccessException() {
        super("Нет доступа или несуществующая ссылка(");
    }
}

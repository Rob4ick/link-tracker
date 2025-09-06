package backend.academy.exceptions;

public class SubscriptionAlreadyExistException extends RuntimeException {
    public SubscriptionAlreadyExistException() {
        super("Вы уже отслеживаете эту ссылку");
    }
}

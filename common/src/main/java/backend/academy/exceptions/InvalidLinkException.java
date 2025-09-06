package backend.academy.exceptions;

public class InvalidLinkException extends RuntimeException {
    public InvalidLinkException() {
        super("Некорректная ссылка. Пока поддерживаются только ссылки на GitHub или StackOverflow");
    }
}

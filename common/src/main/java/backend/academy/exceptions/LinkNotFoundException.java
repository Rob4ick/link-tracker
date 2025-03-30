package backend.academy.exceptions;

public class LinkNotFoundException extends RuntimeException {
    public LinkNotFoundException() {
        super("Ссылка не найдена");
    }
}

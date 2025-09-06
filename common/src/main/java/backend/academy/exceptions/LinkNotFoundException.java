package backend.academy.exceptions;

import lombok.Getter;

@Getter
public class LinkNotFoundException extends RuntimeException {
    private final long userId;
    private final String url;

    public LinkNotFoundException(String url, long userId) {
        super("Ссылка не найдена");
        this.url = url;
        this.userId = userId;
    }
}

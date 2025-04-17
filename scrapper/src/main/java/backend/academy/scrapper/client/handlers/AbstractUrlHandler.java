package backend.academy.scrapper.client.handlers;

import backend.academy.scrapper.client.ResourceData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class AbstractUrlHandler implements UrlHandler {
    protected UrlHandler next;
    private final Pattern pattern;

    protected AbstractUrlHandler(String regex) {
        this.pattern = Pattern.compile(regex);
    }

    @Override
    public void setNext(UrlHandler next) {
        this.next = next;
    }

    protected ResourceData passToNextHandler(String url) {
        if (next != null) {
            return next.handle(url);
        }
        return null;
    }

    public boolean parse(String url) {
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
    }

    protected boolean passToNextParser(String url) {
        if (next != null) {
            return next.parse(url);
        }
        throw new RuntimeException("Некорректная ссылка");
    }
}

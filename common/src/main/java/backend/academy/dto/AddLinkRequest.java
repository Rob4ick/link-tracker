package backend.academy.dto;

import backend.academy.exceptions.InvalidLinkException;
import java.util.List;
import java.util.regex.Pattern;

public record AddLinkRequest(String link, List<String> tags, List<String> filters) {
    private static final Pattern GITHUB_PATTERN = Pattern.compile("^https://github\\.com/.*");
    private static final Pattern STACKOVERFLOW_PATTERN = Pattern.compile("^https://stackoverflow\\.com/.*");

    public AddLinkRequest {
        if (!isValidLink(link)) {
            throw new InvalidLinkException();
        }
    }

    private static boolean isValidLink(String link) {
        return GITHUB_PATTERN.matcher(link).matches()
                || STACKOVERFLOW_PATTERN.matcher(link).matches();
    }
}

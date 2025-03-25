package backend.academy.bot.models;

import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class Link {
    String url;
    private final List<String> tags;
    private final List<String> filters;
}

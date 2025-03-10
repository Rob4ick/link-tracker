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
    private List<String> tags;
    private List<String> filters;
}

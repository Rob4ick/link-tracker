package backend.academy.bot.models;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Link {
    String url;
    private final List<String> tags;
    private final List<String> filters;

    public Link() {
        this.tags = new ArrayList<>();
        this.filters = new ArrayList<>();
    }

    public void addTags(List<String> newTags) {
        this.tags.addAll(newTags);
    }

    public void addFilters(List<String> newFilters) {
        this.filters.addAll(newFilters);
    }

    @Override
    public String toString() {
        String tagsString = (tags == null || tags.isEmpty()) ? "  Тегов нет" : "  Теги: " + String.join(", ", tags);

        String filtersString =
                (filters == null || filters.isEmpty()) ? "  Фильтров нет" : "  Фильтры: " + String.join(", ", filters);

        return url + "\n" + tagsString + "\n" + filtersString + "\n";
    }
}

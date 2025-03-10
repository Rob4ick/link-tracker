package backend.academy.dto;

import java.util.List;

public record LinkResponse(Long id, String url, List<String> tags, List<String> filters) {
    @Override
    public String toString() {
        String tagsString = (tags == null || tags.isEmpty()) ? "  Тегов нет" : "  Теги: " + String.join(", ", tags);

        String filtersString =
                (filters == null || filters.isEmpty()) ? "  Фильтров нет" : "  Фильтры: " + String.join(", ", filters);

        return url + "\n" + tagsString + "\n" + filtersString + "\n";
    }
}

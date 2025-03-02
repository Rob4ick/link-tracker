package backend.academy.dto;

import java.util.List;

public record LinkResponse(Long id, String url, List<String> tags, List<String> filters) {
    public String print() {
        StringBuilder link = new StringBuilder();

        link.append(url).append("\n    Теги: ");
        if (tags.isEmpty()) {
            link.append("тегов нет");
        }
        link.append(String.join(", ", tags)).append("\n    Фильтры: ");
        if (filters.isEmpty()) {
            link.append("фильтров нет");
        }
        link.append(String.join(", ", filters)).append("\n");
        return  link.toString();
    }
}

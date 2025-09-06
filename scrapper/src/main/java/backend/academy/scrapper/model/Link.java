package backend.academy.scrapper.model;

import java.util.List;

public record Link(long id, String url, List<String> tags, List<String> filters) {}

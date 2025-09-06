package backend.academy.scrapper.client;

import java.time.ZonedDateTime;

public record ResourceData(String title, String userName, ZonedDateTime createdAt, String body) {}

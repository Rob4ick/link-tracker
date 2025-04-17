package backend.academy.scrapper.client;

import java.time.ZonedDateTime;

public record ResourceData(ZonedDateTime lastUpdateTime, ZonedDateTime createTime) {}

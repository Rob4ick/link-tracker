package backend.academy.scrapper.client.gitHub;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;

public record GitHubResponse(
        @JsonProperty("title") String title,
        @JsonProperty("user") User user,
        @JsonProperty("created_at") ZonedDateTime createdAt,
        @JsonProperty("body") String body) {
    public record User(@JsonProperty("login") String login) {}
}

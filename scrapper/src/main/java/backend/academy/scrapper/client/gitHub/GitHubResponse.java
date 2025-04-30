package backend.academy.scrapper.client.gitHub;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;

public record GitHubResponse(
        @JsonProperty("created_at") ZonedDateTime createdAt,
        @JsonProperty("updated_at") ZonedDateTime updatedAt,
        @JsonProperty("pushed_at") ZonedDateTime pushedAt) {}

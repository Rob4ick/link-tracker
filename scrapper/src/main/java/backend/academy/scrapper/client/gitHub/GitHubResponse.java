package backend.academy.scrapper.client.gitHub;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;

public record GitHubResponse(
        @JsonProperty("created_at") ZonedDateTime created_at,
        @JsonProperty("updated_at") ZonedDateTime updated_at,
        @JsonProperty("pushed_at") ZonedDateTime pushed_at) {}

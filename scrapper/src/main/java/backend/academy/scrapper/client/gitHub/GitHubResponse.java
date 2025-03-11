package backend.academy.scrapper.client.gitHub;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GitHubResponse {
    @JsonProperty("created_at")
    private ZonedDateTime created_at;

    @JsonProperty("updated_at")
    private ZonedDateTime updated_at;

    @JsonProperty("pushed_at")
    private ZonedDateTime pushed_at;
}

package backend.academy.scrapper.client;

import java.time.ZonedDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ResourceData {
    private ZonedDateTime lastUpdateTime;
    private ZonedDateTime createTime;
}

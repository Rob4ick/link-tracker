package backend.academy.scrapper.client;

import java.time.ZonedDateTime;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ResourceData {
    private ZonedDateTime lastUpdateTime;
    private ZonedDateTime createTime;
}

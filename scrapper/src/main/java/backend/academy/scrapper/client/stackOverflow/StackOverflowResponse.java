package backend.academy.scrapper.client.stackOverflow;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StackOverflowResponse {
    @JsonProperty("items")
    private List<Items> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Items {
        @JsonProperty("last_activity_date")
        private long lastActivityDate;

        @JsonProperty("creation_date")
        private long creationDate;

        @JsonProperty("last_edit_date")
        private long lastEditDate;

        public ZonedDateTime getLastActivityDate() {
            return creationAsZonedDateTime(lastActivityDate);
        }

        public ZonedDateTime getCreationDate() {
            return creationAsZonedDateTime(creationDate);
        }

        public ZonedDateTime getLastEditDate() {
            return creationAsZonedDateTime(lastEditDate);
        }

        public ZonedDateTime creationAsZonedDateTime(long date) {
            return Instant.ofEpochSecond(date).atZone(ZoneId.of("UTC"));
        }
    }
}

package backend.academy.scrapper.client.stackOverflow;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

public record StackOverflowResponse(@JsonProperty("items") List<Items> items) {
    public record Items(
        @JsonProperty("creation_date")
        long creationDate,
        @JsonProperty("last_edit_date")
        long lastEditDate
    ) {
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

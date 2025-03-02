package backend.academy.bot.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;

public record MyUpdate(@Positive long id, URI url,
                       @NotEmpty String description, @NotEmpty List< @Positive Long> tgChatIds) {
}

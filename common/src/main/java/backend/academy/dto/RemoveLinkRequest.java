package backend.academy.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record RemoveLinkRequest(
        @NotBlank(message = "URL не должно быть пустым") @URL(message = "Неверный формат ссылки") String link) {}

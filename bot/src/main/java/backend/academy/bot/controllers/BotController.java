package backend.academy.bot.controllers;

import backend.academy.bot.models.MyUpdate;
import backend.academy.bot.services.BotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class BotController {
    private final BotService botService;

    @PostMapping("/updates")
    public ResponseEntity<?> handleUpdates(@Valid @RequestBody MyUpdate update) {
        log.info(update.toString());
        botService.processUpdate(update);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

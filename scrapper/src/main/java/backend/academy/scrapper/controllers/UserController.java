package backend.academy.scrapper.controllers;

import backend.academy.scrapper.database.orm.OrmUserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("tg-chat")
@AllArgsConstructor
public class UserController {
    private final OrmUserService userService;

    @PostMapping("{id}")
    public ResponseEntity<Void> postTgChat(@PathVariable("id") Long id) {
        log.info("Posting tg_chat");

        userService.save(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTgChat(@PathVariable("id") Long id) {
        log.info("Deleting tg_chat");

        userService.delete(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}

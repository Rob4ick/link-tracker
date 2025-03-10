package backend.academy.scrapper.controllers;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.scrapper.LinkService;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("links")
@AllArgsConstructor
public class LinkController {
    private LinkService linkService;

    @DeleteMapping()
    public ResponseEntity<Void> deleteLink(
            @RequestHeader("Tg-Chat-Id") Long tgChatId, @RequestBody RemoveLinkRequest link) {
        log.info("Deleting links");
        log.info("tg_chat_id: " + tgChatId);
        log.info("link: " + link);

        linkService.deleteLink(tgChatId, link);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<ListLinksResponse> getLinks(@RequestHeader("Tg-Chat-Id") Long tgChatId) {
        log.info("Getting links");

        List<LinkResponse> links = linkService.getLinks(tgChatId);
        ListLinksResponse response = new ListLinksResponse(links, links.size());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<LinkResponse> postLink(
            @RequestHeader("Tg-Chat-Id") Long tgChatId, @RequestBody AddLinkRequest addLinkRequest) {
        log.info("Posting links");
        log.info("tg_chat_id: " + tgChatId);
        log.info("link: " + addLinkRequest);

        LinkResponse response = linkService.postLink(tgChatId, addLinkRequest);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

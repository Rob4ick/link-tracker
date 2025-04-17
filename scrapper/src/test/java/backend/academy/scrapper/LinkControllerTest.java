package backend.academy.scrapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.scrapper.service.LinkService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class LinkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private LinkService linkService;

    @Test
    @DisplayName("Проверка корректного Post-запроса")
    void test1() throws Exception {
        Long tgChatId = 1L;
        AddLinkRequest request = new AddLinkRequest("https://example.com", List.of(), List.of());
        LinkResponse response = new LinkResponse(1L, "https://example.com", List.of(), List.of());

        Mockito.when(linkService.save(tgChatId, request)).thenReturn(response);

        mockMvc.perform(post("/links")
                        .header("Tg-Chat-Id", tgChatId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.url").value("https://example.com"));
    }

    @Test
    @DisplayName("Не передаем заголовок чат Id в Post-запрос")
    void test2() throws Exception {
        AddLinkRequest request = new AddLinkRequest("https://example.com", List.of(), List.of());

        mockMvc.perform(post("/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Проверка корректного Delete-запроса")
    void test3() throws Exception {
        Long tgChatId = 1L;
        RemoveLinkRequest request = new RemoveLinkRequest("https://example.com");

        mockMvc.perform(delete("/links")
                        .header("Tg-Chat-Id", tgChatId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Проверка корректного Get-запроса")
    void test4() throws Exception {
        Long tgChatId = 1L;

        mockMvc.perform(get("/links").header("Tg-Chat-Id", tgChatId)).andExpect(status().isOk());
    }

    @Test
    @DisplayName("Не передаем заголовок чат Id в Get-запрос")
    void test5() throws Exception {
        mockMvc.perform(get("/links")).andExpect(status().isBadRequest());
    }
}

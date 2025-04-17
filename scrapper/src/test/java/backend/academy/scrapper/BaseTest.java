package backend.academy.scrapper;

import backend.academy.scrapper.client.handlers.GitHubHandler;
import backend.academy.scrapper.client.handlers.StackOverflowHandler;
import backend.academy.scrapper.service.LinkService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootTest(properties = "spring.profiles.active=test")
@AutoConfigureMockMvc
public abstract class BaseTest {

    @Autowired
    protected GitHubHandler gitHubHandler;

    @Autowired
    protected StackOverflowHandler stackOverflowHandler;

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @MockBean
    protected LinkService linkService;

    @Autowired
    protected WebClient.Builder webClientBuilder;
}

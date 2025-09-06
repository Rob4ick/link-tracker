// package backend.academy.scrapper;
//
// import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
// import static com.github.tomakehurst.wiremock.client.WireMock.get;
// import static com.github.tomakehurst.wiremock.client.WireMock.ok;
// import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
// import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
// import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;
//
// import backend.academy.scrapper.client.ResourceData;
// import com.github.tomakehurst.wiremock.junit5.WireMockTest;
// import java.time.ZonedDateTime;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.springframework.http.HttpHeaders;
//
// @WireMockTest(httpPort = 8080)
// class GitHubHandlerTest extends BaseTest {
//
//    @Test
//    @DisplayName("Парсим валидные ссылки на гитхаб")
//    void test1() {
//        assertTrue(gitHubHandler.parse("https://github.com/user/repo"));
//        assertTrue(gitHubHandler.parse("http://github.com/user/repo"));
//        assertTrue(gitHubHandler.parse("www.github.com/user/repo"));
//        assertTrue(gitHubHandler.parse("github.com/user/repo"));
//    }
//
//    @Test
//    @DisplayName("Парсим неправильные ссылки")
//    void test2() {
//        assertFalse(gitHubHandler.parse("https://gitlab.com/user/repo"));
//        assertFalse(gitHubHandler.parse("https://github.com/"));
//        assertFalse(gitHubHandler.parse("https://github.com/user"));
//    }
//
//    @Test
//    @DisplayName("Обрабатываем валидные ссылки, получаем ResourceData")
//    void test3() {
//        stubFor(get(urlEqualTo("/repos/user/repo"))
//                .withHeader("Authorization", equalTo("Bearer test-token"))
//                .willReturn(
//                        okJson("{\"created_at\":\"2023-01-01T00:00:00Z\",\"updated_at\":\"2023-01-02T00:00:00Z\"}")));
//
//        ResourceData result = gitHubHandler.handle("https://github.com/user/repo");
//
//        assertNotNull(result);
//        assertEquals(ZonedDateTime.parse("2023-01-02T00:00:00Z"), result.createTime());
//        assertEquals(ZonedDateTime.parse("2023-01-01T00:00:00Z"), result.lastUpdateTime());
//    }
//
//    @Test
//    @DisplayName("Обработка неправильных ссылок")
//    void test4() {
//        String url = "https://gitlab.com/user/repo";
//
//        assertNull(gitHubHandler.handle(url));
//    }
//
//    @Test
//    @DisplayName("Проверяем доступ к корректной ссылке")
//    void test5() {
//        String url = "https://github.com/user/repo";
//
//        stubFor(get(urlEqualTo("/repos/user/repo"))
//                .withHeader(HttpHeaders.AUTHORIZATION, equalTo("Bearer test-token"))
//                .willReturn(ok()));
//
//        assertTrue(gitHubHandler.isRepoAvailable(url));
//    }
//
//    @Test
//    @DisplayName("Проверяем доступ к неправильной ссылке")
//    void test6() {
//        String url = "https://gitlab.com/user/repo";
//
//        assertThrows(RuntimeException.class, () -> gitHubHandler.isRepoAvailable(url));
//    }
// }

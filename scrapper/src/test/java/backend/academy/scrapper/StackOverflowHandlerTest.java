// package backend.academy.scrapper;
//
// import static com.github.tomakehurst.wiremock.client.WireMock.get;
// import static com.github.tomakehurst.wiremock.client.WireMock.ok;
// import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
// import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
// import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;
//
// import backend.academy.exceptions.NoAccessException;
// import backend.academy.scrapper.client.ResourceData;
// import com.github.tomakehurst.wiremock.junit5.WireMockTest;
// import java.time.ZonedDateTime;
// import org.junit.jupiter.api.Assertions;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
//
// @WireMockTest(httpPort = 8080)
// class StackOverflowHandlerTest extends BaseTest {
//
//    @Test
//    @DisplayName("Парсинг корректной ссылки на вопрос")
//    void test1() {
//        assertTrue(stackOverflowHandler.parse("https://stackoverflow.com/questions/12345678/example-question"));
//    }
//
//    @Test
//    @DisplayName("Парсим некорректную ссылку")
//    void test2() {
//        Assertions.assertFalse(stackOverflowHandler.parse("https://example.com/questions/12345678"));
//    }
//
//    @Test
//    @DisplayName("Обработка валидной ссылки получаем дату")
//    void test3() {
//        stubFor(
//                get(urlEqualTo("/questions/12345678?y=&site=stackoverflow"))
//                        .willReturn(
//                                okJson(
//                                        """
//            {
//              "items": [
//                {
//                  "creation_date": 1680000000,
//                  "last_edit_date": 1680050000
//                }
//              ]
//            }
//        """)));
//
//        ResourceData result =
//                stackOverflowHandler.handle("https://stackoverflow.com/questions/12345678/example-question");
//
//        assertNotNull(result);
//        assertEquals(ZonedDateTime.parse("2023-03-29T00:33:20Z[UTC]"), result.createTime());
//        assertEquals(ZonedDateTime.parse("2023-03-28T10:40Z[UTC]"), result.lastUpdateTime());
//    }
//
//    @Test
//    @DisplayName("Проверяем доступ к ссылке")
//    void test4() {
//        stubFor(get(urlEqualTo("/questions/12345678?y=&site=stackoverflow")).willReturn(ok()));
//
//        boolean available =
//                stackOverflowHandler.isRepoAvailable("https://stackoverflow.com/questions/12345678/example-question");
//
//        assertTrue(available);
//    }
//
//    @Test
//    @DisplayName("Переход к следующему обработчику")
//    void test5() {
//        assertNull(stackOverflowHandler.handle("https://example.com/questions/12345678"));
//    }
//
//    @Test
//    @DisplayName("Нет доступа к ссылке")
//    void test6() {
//        stubFor(get(urlEqualTo("/12345678?y=&site=stackoverflow"))
//                .willReturn(com.github.tomakehurst.wiremock.client.WireMock.status(403)));
//
//        assertThrows(
//                NoAccessException.class,
//                () -> stackOverflowHandler.isRepoAvailable(
//                        "https://stackoverflow.com/questions/12345678/example-question"));
//    }
// }

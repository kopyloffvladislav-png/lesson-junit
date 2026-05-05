package package1;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.List;
import java.util.stream.Stream;

import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class WebTest {

    @BeforeAll
    static void configure() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserVersion = "114.0.5735.90";
        Configuration.browserSize = "1920x1080";
    }

    @Disabled
    @ValueSource(strings = {"Selenide", "Allure"})
    @ParameterizedTest(name = "Результаты поиска запроса {0} не пустые")
    void commonSearchTest(String testData) {
        open("https://ya.ru/");
        $("#text").setValue(testData).pressEnter();
        $$("#search-result").shouldBe(CollectionCondition.sizeGreaterThan(0));
    }

    @Disabled
    @CsvSource(value = {
            "Selenide|Мы с гордостью заявляем, что ",
            "Allure java| Public. Notifications You must be signed in to change notification settings. Fork 237."
    },
            delimiter = '|')
    @ParameterizedTest(name = "Результаты поиска содержит текст {1} не пустые для запроса {0}")
    void complexSearchTest(String testData, String expectedResult) {
        open("https://ya.ru/");
        $("#text").setValue(testData).pressEnter();
        $$("#search-result")
                .first()
                .shouldHave(text(expectedResult));
    }

    static Stream<Arguments> dataProviderForSelenideSiteMenuTest() {
        return Stream.of(
                Arguments.of(Lang.EN, List.of("Quick start", "Docs", "FAQ", "Blog", "Javadoc", "Users", "Quotes")),
                Arguments.of(Lang.RU, List.of("С чего начать?", "Док", "ЧАВО", "Блог", "Javadoc", "Пользователи", "Отзывы"))
        );
    }

    @MethodSource("dataProviderForSelenideSiteMenuTest")
    @ParameterizedTest(name = "Для локали {0} отображаются кнопки {1}")
    void selenideSiteMenuTest(Lang lang, List<String> expectedButtons) {
        open("https://selenide.org/");
        $$("#languages a").find(text(lang.name())).click();
        $$(".main-menu-pages a")
                .filter(visible)
                .shouldHave(texts(expectedButtons));

    }

    @EnumSource(Lang.class)
    @ParameterizedTest
    void selenideMenuEnumTest(Lang lang) {
        open("https://selenide.org/");
        $$("#languages a").find(text(lang.name())).click();
        $("#selenide-logo").shouldBe(visible);
    }
}

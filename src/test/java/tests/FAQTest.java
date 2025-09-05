package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertFalse;

class FAQTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,6,7}) // все вопросы раздела
    void faqAnswerIsShown(int index) {
        MainPage main = new MainPage(driver);
        main.acceptCookiesIfPresent();
        main.openFaqAndClickQuestion(index);
        String answer = main.getAnswerText(index);
        assertFalse(answer.isEmpty(), "Ошибка с ответом для вопроса с индексом " + index);
    }
}

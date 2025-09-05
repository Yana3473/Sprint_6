package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.ConfirmationPage;
import pages.MainPage;
import pages.OrderPage;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderTest extends BaseTest {

    static Stream<Object[]> orders() {
        return Stream.of(
                new Object[]{true,  "Яна", "Кочеткова", "Москва", "Сокольники", "89998887766", "20.09.2025", "двое суток", "черный", "Ало, Бэн, ай нид хэлп"},
                new Object[]{false, "Анна", "Носикова", "СПб", "Лесная", "89991234567", "25.08.2025", "сутки", "серый", "хаюхай"}
        );
    }

    @ParameterizedTest
    @MethodSource("orders")
    void canPlaceOrder(boolean useTopButton,
                       String name, String surname, String address, String metro, String phone,
                       String date, String period, String color, String comment) {

        MainPage main = new MainPage(driver);
        main.acceptCookiesIfPresent();

        if (useTopButton) {
            main.clickOrderTop();
        } else {
            main.clickOrderBottom();
        }

        OrderPage order = new OrderPage(driver);
        order.fillFirstForm(name, surname, address, metro, phone);
        order.fillSecondForm(date, period, color, comment);

        ConfirmationPage confirm = new ConfirmationPage(driver);
        String text = confirm.getSuccessText();
        assertTrue(text.contains("Заказ оформлен"), "Заказ не оформлен" + text);
    }
}

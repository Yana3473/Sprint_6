package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    // Куки
    private final By cookieAcceptBtn = By.id("rcc-confirm-button");

    // Обе кнопки «Заказать»
    private final By orderButtons = By.xpath("//button[contains(@class,'Button_Button') and normalize-space(text())='Заказать']");

    // FAQ
    private final By faqQuestions = By.cssSelector(".accordion__button");
    private final By faqAnswers  = By.cssSelector(".accordion__panel");

    public void acceptCookiesIfPresent() {
        List<WebElement> els = driver.findElements(cookieAcceptBtn);
        if (!els.isEmpty()) {
            els.get(0).click();
        }
    }

    public void clickOrderTop() {
        List<WebElement> buttons = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(orderButtons, 0));
        scrollIntoView(buttons.get(0));
        buttons.get(0).click();
    }

    public void clickOrderBottom() {
        List<WebElement> buttons = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(orderButtons, 1));
        WebElement last = buttons.get(buttons.size() - 1);
        scrollIntoView(last);
        last.click();
    }

    public void openFaqAndClickQuestion(int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(faqQuestions));
        List<WebElement> qs = driver.findElements(faqQuestions);
        WebElement q = qs.get(index);
        scrollIntoView(q);
        q.click();
        wait.until(d -> {
            List<WebElement> ans = d.findElements(faqAnswers);
            return ans.size() > index && ans.get(index).isDisplayed();
        });
    }

    public String getAnswerText(int index) {
        List<WebElement> ans = driver.findElements(faqAnswers);
        return ans.get(index).getText();
    }

    private void scrollIntoView(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }
}



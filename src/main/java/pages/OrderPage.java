package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    // Первая форма
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroInput = By.cssSelector(".select-search__input"); // поле ввода станции
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[normalize-space()='Далее']");

    // Вторая форма
    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalDropdown = By.cssSelector(".Dropdown-control");
    private By rentalOption(String text) {
        return By.xpath("//div[contains(@class,'Dropdown-menu')]//div[normalize-space()='" + text + "']");
    }
    private final By blackColor = By.id("black");
    private final By greyColor = By.id("grey");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By finalOrderButton = By.xpath("//button[normalize-space()='Заказать']");
    private final By confirmYesButton = By.xpath("//button[normalize-space()='Да']");

    public void fillFirstForm(String name, String surname, String address, String metro, String phone) {
        wait.until(ExpectedConditions.elementToBeClickable(nameField)).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        WebElement metroEl = driver.findElement(metroInput);
        metroEl.sendKeys(metro);
        metroEl.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondForm(String date, String period, String color, String comment) {
        WebElement dateEl = wait.until(ExpectedConditions.elementToBeClickable(dateField));
        dateEl.click();
        dateEl.sendKeys(date);
        dateEl.sendKeys(Keys.ENTER);

        driver.findElement(rentalDropdown).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(rentalOption(period)));
        driver.findElement(rentalOption(period)).click();

        // цвет
        if ("черный".equalsIgnoreCase(color) || "black".equalsIgnoreCase(color)) {
            driver.findElement(blackColor).click();
        } else if ("серый".equalsIgnoreCase(color) || "grey".equalsIgnoreCase(color)) {
            driver.findElement(greyColor).click();
        }

        driver.findElement(commentField).sendKeys(comment);

        driver.findElement(finalOrderButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmYesButton)).click();
    }
}

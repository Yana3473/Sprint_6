package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ConfirmationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    private final By successHeader = By.cssSelector(".Order_ModalHeader__3FDaJ");

    public String getSuccessText() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader));
        return header.getText();
    }
}

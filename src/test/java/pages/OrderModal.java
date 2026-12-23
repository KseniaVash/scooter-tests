package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderModal {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//div[contains(@class,'modal')]//h2")
    private WebElement modalTitle;

    @FindBy(xpath = "//div[contains(text(),'успешно') or contains(text(),'спешно') or contains(text(),'заказ') or contains(text(),'аказ')]")
    private WebElement successMessage;

    @FindBy(xpath = "//button[contains(text(),'Хорошо') or contains(text(),'акрыть') or contains(text(),'к')]")
    private WebElement closeButton;

    public OrderModal(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public boolean isSuccessDisplayed() {
        try {
            WebElement modal = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'modal')]//*[contains(text(),'успешно') or contains(text(),'Успешно') or contains(text(),'Готово') or contains(text(),'готово')]")
            ));
            return modal.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOrderTextPresent() {
        try {
            List<WebElement> elements = driver.findElements(
                    By.xpath("//*[contains(text(),'заказ') or contains(text(),'Заказ')]")
            );
            return !elements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void close() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(text(),'Хорошо') or contains(text(),'закрыть') or contains(text(),'к')]")
        );
        if (!buttons.isEmpty()) {
            buttons.get(0).click();
        }
    }
}
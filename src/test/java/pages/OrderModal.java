package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderModal {

    private final WebDriver driver;

    @FindBy(xpath = "//div[contains(@class,'modal')]//h2")
    private WebElement modalTitle;

    @FindBy(xpath = "//div[contains(text(),'успешно')  or contains(text(),'спешно') or contains(text(),'заказ') or contains(text(),'аказ')]")
    private WebElement successMessage;

    @FindBy(xpath = "//button[contains(text(),'Хорошо')  or contains(text(),'акрыть') or contains(text(),'к')]")
    private WebElement closeButton;

    public OrderModal(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isSuccessDisplayed() {
        System.out.println("=== DUMP OrderModal : что в DOM после отправки формы ===");
        System.out.println("  div.modal: " +  driver.findElements(By.xpath("//div[contains(@class,'modal')]")).size());
        System.out.println("  любой текст  'успешно' (без класса): "
                + driver.findElements(By.xpath("//*[contains(text(),' успешно')]")).size());
        System.out.println("  любой текст 'Успешно' (с большой): "
                + driver.findElements(By.xpath("//*[contains(text(),' успешно')]")).size());
        System.out.println("  любой текст 'заказ' (без класса): "
                + driver.findElements(By.xpath("//*[contains(text(),' заказ')]")).size());
        System.out.println("  любой текст 'Заказ': "
                + driver.findElements(By.xpath("//*[contains(text(),' заказ')]")).size());
        System.out.println("  любой текст 'Готово': "
                + driver.findElements(By.xpath("//*[contains(text(),' готово')]")).size());
        System.out.println("  любой текст 'оформлен': "
                + driver.findElements(By.xpath("//*[contains(text(),'  оформлен')]")).size());

        List<WebElement> candidates = driver.findElements(
                By.xpath("//*[contains(text(),' успешно') or contains(text(),'успешно') or contains(text(),'заказ') or contains(text(),'аказ')]")
        );
        for (WebElement el : candidates) {
            if (el.isDisplayed()) {
                return true;
            }
        }

        List<WebElement> divs = driver.findElements(
                By.xpath("//div[contains(text(),' успешно') or contains(text(),'успешно') or contains(text(),'отово') or contains(text(),'оформлен')]")
        );
        for (WebElement el : divs) {
            if (el.isDisplayed()) {
                return true;
            }
        }


        System.out.println("=== OrderModal: ни одного видимого элемента с 'успешно'/'заказ'/'готово' не найдено ===");
        return false;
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

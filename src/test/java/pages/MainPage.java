package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Заголовок страницы
    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    // Кнопка «Войти»
    @FindBy(xpath = "//button[contains(text(),'Войти')]")
    private WebElement loginButton;

    @FindBy(xpath = "(//button[contains(text(),'Заказать')])[1]")
    private WebElement orderButtonTop;

    @FindBy(xpath = "(//button[contains(text(),'Заказать')])[2]")
    private WebElement orderButtonBottom;

    @FindBy(xpath = "//div[contains(@class,'accordion')]//div[contains(@class,'accordion__button')]")
    private WebElement faqQuestionButton;

    @FindBy(xpath = "//input[@placeholder='* Имя']")
    private WebElement nameField;

    @FindBy(xpath = "//input[@placeholder='* Фамилия']")
    private WebElement surnameField;

    @FindBy(xpath = "//input[@placeholder='* Адрес: куда привезти заказ']")
    private WebElement addressField;

    @FindBy(xpath = "//input[@placeholder='* Станция метро']")
    private WebElement metroField;

    @FindBy(xpath = "(//input[contains(@placeholder,'Телефон: на него позвонит курьер')])[1]")
    private WebElement phoneField;

    @FindBy(id = "subscription")
    private WebElement subscriptionCheckbox;

    @FindBy(xpath = "//button[contains(text(),'Далее')]")
    private WebElement nextStepButton;

    // Кнопка «Заказать» внутри формы (финальный шаг)
    @FindBy(xpath = "//form//button[contains(text(),'Заказать')]")
    private WebElement formOrderButton;

    public void clickOrderTop() {
        clickOrderBottom();
    }

    public void clickOrderBottom() {
        orderButtonBottom.click();
    }

    public void acceptCookies() {
        List<WebElement> banners = driver.findElements(
                By.xpath("//div[contains(@class,'CookieConsent')]")
        );
        if (!banners.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelector('.App_CookieConsent__1yUIN').remove();"
            );
        }
    }

    public void openFaqAnswer(int index) {
        driver.findElement(
                By.xpath("(//div[contains(@class,'accordion')]//div[contains(@class,'accordion__button')])[" + index + "]")
        ).click();
    }

    public boolean isFaqAnswerVisible(int index) {
        List<WebElement> accordions = driver.findElements(
                By.xpath("//div[contains(@class,'accordion')]")
        );
        if (accordions.size() >= index) {
            return accordions.get(index - 1).isDisplayed();
        }
        return false;
    }

    public void fillOrderForm(String name, String surname, String address, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='* Имя']")));
        nameField.sendKeys(name);
        surnameField.sendKeys(surname);
        addressField.sendKeys(address);

        phoneField.sendKeys(phone);
        nextStepButton.click();
    }

    public void confirmOrder() {
        String[] texts = {"Заказать", "Подтвердить", "Отправить", "Далее"};
        WebElement clicked = null;
        for (String text : texts) {
            List<WebElement> found = driver.findElements(By.xpath("//button[contains(text(),'" + text + "')]"));
            for (WebElement el : found) {
                if (el.isDisplayed()) {
                    clicked = el;
                    break;
                }
            }
            if (clicked != null) {
                break;
            }
        }
        if (clicked == null) {

            List<WebElement> any = driver.findElements(By.xpath("//button"));
            for (WebElement el : any) {
                if (el.isDisplayed()) {
                    clicked = el;
                    break;
                }
            }
        }
        if (clicked == null) {
            throw new NoSuchElementException(
                    "Не найдена видимая кнопка отправки (Далее/Заказать/Подтвердить/Отправить). " +
                            "Открыть F12 и посмотреть подробности."
            );
        }
        clicked.click();
    }
}

package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;
import pages.OrderModal;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderScooterTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.education-services.ru");
        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
    }

    @ParameterizedTest
    @CsvSource({
            "top, Иван, Иванов, ул. Ленина 1, +79001112233",
            "bottom, Иван, Иванов, ул. Ленина 1, +79001112233",
            "top, Мария, Ветрова, пр-т Мира 15 кв 7, +79004445566",
            "bottom, Мария, Ветрова, пр-т Мира 15 кв 7, +79004445566"
    })
    @DisplayName("Заказ самоката")
    void orderScooter(String buttonType, String name, String surname, String address, String phone) {
        if ("top".equals(buttonType)) {
            mainPage.clickOrderTop();
        } else {
            mainPage.clickOrderBottom();
        }
        mainPage.fillOrderForm(name, surname, address, phone);
        mainPage.confirmOrder();

        OrderModal modal = new OrderModal(driver);
        assertTrue(modal.isOrderTextPresent(),
                "После отправки формы на странице должен присутствовать текст 'заказ'");
    }

    @Test
    @DisplayName("Заказ в Chrome — баг найден автотестом")
    void orderInChromeBugReproduced() {
        mainPage.clickOrderTop();
        mainPage.fillOrderForm("Тест", "Багов", "ул. Тестовая 1", "+79000000000");
        mainPage.confirmOrder();

        OrderModal modal = new OrderModal(driver);
        assertTrue(modal.isSuccessDisplayed(),
                "Должно появиться всплывающее окно об успешном создании заказа");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
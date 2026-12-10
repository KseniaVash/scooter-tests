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
            "Иван, Иванов, ул. Ленина 1, +79001112533",
            "Мария, Ветрова, пр-т Мира 15 кв 7, +79004445566"
    })
    @DisplayName("Заказ самоката через верхнюю кнопку")
    void orderViaTopButton(String name, String surname, String  address, String phone) {
        mainPage.clickOrderTop();
        mainPage.fillOrderForm(name, surname, address, phone);
        mainPage.confirmOrder();

        OrderModal modal = new OrderModal(driver);
        assertTrue(modal.isSuccessDisplayed(),
                "Должно появиться всплывающее  окно об успешном создании заказа");
    }

    @ParameterizedTest
    @CsvSource({
            "Иван, Иванов, ул. Ленина 1, +79001112233",
            "Мария, Ветрова, пр-т Мира 15 кв 7, +79004445566"
    })
    @DisplayName("Заказ самоката через нижнюю кнопку")
    void orderViaBottomButton(String name, String surname,  String address, String phone) {
        mainPage.clickOrderBottom();
        mainPage.fillOrderForm(name, surname, address, phone);
        mainPage.confirmOrder();

        OrderModal modal = new OrderModal(driver);
        assertTrue(modal.isSuccessDisplayed(),
                "Должно появиться всплывающее  окно об успешном создании заказа");
    }

    @Test
    @Disabled("Известный баг в Chrome: заказ не  оформляется. Воспроизводится только в Chrome.")
    @DisplayName("Заказ в Chrome — отключён до  исправления бага (баг найден автотестом)")
    void orderInChromeDisabledUntilBugFixed() {
        mainPage.clickOrderTop();
        mainPage.fillOrderForm("Тест", "Багов ", "ул. Тестовая 1", "+79000000000");
        mainPage.confirmOrder();

        OrderModal modal = new OrderModal(driver);
        assertTrue(modal.isSuccessDisplayed());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FaqDropdownTest {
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
            "1",
            "2",
            "3"
    })
    @org.junit.jupiter.api.DisplayName("Стрелочка вопроса открывает текст ответа")
    void faqItemOpensItsAnswer(int index) {
        mainPage.openFaqAnswer(index);

        assertTrue(mainPage.isFaqAnswerVisible(index),
                "После клика по вопросу " + index + " должен показаться текст ответа");

        String answerText = mainPage.getFaqAnswerText(index);
        assertNotNull(answerText, "Текст ответа на вопрос " + index + " не должен быть null");
        assertTrue(!answerText.isEmpty(),
                "Текст ответа на вопрос " + index + " не должен быть пустым");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
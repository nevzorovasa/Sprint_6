package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import utils.WebDriverFactory;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccordionTests {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.getWebDriver(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.scrollToFaqHeader();
    }

    @Test
    public void checkAccordionFirstItemText() {
        mainPage.clickAccordionQuestion(0);
        String answerText = mainPage.getAccordionAnswerText(0);
        assertEquals("Сутки — 400 рублей. Оплата курьеру — наличными или картой.", answerText);
    }

    @Test
    public void checkAccordionSecondItemText() {
        mainPage.clickAccordionQuestion(1);
        String answerText = mainPage.getAccordionAnswerText(1);
        assertEquals("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", answerText);
    }

    @Test
    public void checkAccordionThirdItemText() {
        mainPage.clickAccordionQuestion(2);
        String answerText = mainPage.getAccordionAnswerText(2);
        assertEquals("Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", answerText);
    }

    @Test
    public void checkAccordionFourthItemText() {
        mainPage.clickAccordionQuestion(3);
        String answerText = mainPage.getAccordionAnswerText(3);
        assertEquals("Только начиная с завтрашнего дня. Но скоро станем расторопнее.", answerText);
    }

    @Test
    public void checkAccordionFifthItemText() {
        mainPage.clickAccordionQuestion(4);
        String answerText = mainPage.getAccordionAnswerText(4);
        assertEquals("Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", answerText);
    }

    @Test
    public void checkAccordionSixthItemText() {
        mainPage.clickAccordionQuestion(5);
        String answerText = mainPage.getAccordionAnswerText(5);
        assertEquals("Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", answerText);
    }

    @Test
    public void checkAccordionSeventhItemText() {
        mainPage.clickAccordionQuestion(6);
        String answerText = mainPage.getAccordionAnswerText(6);
        assertEquals("Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", answerText);
    }

    @Test
    public void checkAccordionEighthItemText() {
        mainPage.clickAccordionQuestion(7);
        String answerText = mainPage.getAccordionAnswerText(7);
        assertEquals("Да, обязательно. Всем самокатов! И Москве, и Московской области.", answerText);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    // Кнопка "Заказать" в заголовке
    private final By orderHeaderButton = By.xpath(".//button[@class='Button_Button__ra12g' and text()='Заказать']");
    // Кнопка "Заказать" в центре страницы
    private final By orderMiddleButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");
    // Кнопка принятия куки
    private final By cookieButton = By.id("rcc-confirm-button");
    // Заголовок раздела "Вопросы о важном"
    private final By faqHeader = By.xpath(".//div[text()='Вопросы о важном']");
    // Аккордеон - Вопросы (массив элементов)
    private final By accordionQuestions = By.xpath(".//div[@class='accordion__button']");
    // Аккордеон - Ответы (массив элементов)
    private final By accordionAnswers = By.xpath(".//div[@class='accordion__panel']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    public void scrollToFaqHeader() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(faqHeader));
    }

    public void clickAccordionQuestion(int index) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(driver.findElements(accordionQuestions).get(index)))
                .click();
    }

    public String getAccordionAnswerText(int index) {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(driver.findElements(accordionAnswers).get(index)))
                .getText();
    }

    public void clickOrderHeaderButton() {
        driver.findElement(orderHeaderButton).click();
    }

    public void clickOrderMiddleButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(orderMiddleButton));
        driver.findElement(orderMiddleButton).click();
    }
}

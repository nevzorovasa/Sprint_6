package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    // Поле "Имя"
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");
    // Поле "Фамилия"
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    // Поле "Адрес"
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле "Станция метро"
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");
    // Выпадающий список станции метро
    private final By metroDropdownOption = By.xpath(".//div[@class='select-search__select']//li");
    // Поле "Телефон"
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "Далее"
    private final By nextButton = By.xpath(".//button[text()='Далее']");
    // Поле "Когда привезти самокат"
    private final By dateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Выбор даты из календаря
    private final By selectedDate = By.xpath(".//div[contains(@class, 'react-datepicker__day--selected')]");
    // Выпадающий список "Срок аренды"
    private final By rentalPeriodDropdown = By.xpath(".//div[text()='* Срок аренды']");
    // Опция в выпадающем списке срока аренды
    private final By rentalPeriodOption = By.xpath(".//div[@class='Dropdown-option']");
    // Чекбокс "Черный жемчуг"
    private final By blackPearlCheckbox = By.id("black");
    // Чекбокс "Серая безысходность"
    private final By greyHopelessnessCheckbox = By.id("grey");
    // Поле "Комментарий для курьера"
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Кнопка "Заказать"
    private final By orderButton = By.xpath(".//button[text()='Заказать' and @class='Button_Button__ra12g Button_Middle__1CSJM']");
    // Кнопка "Да" в модальном окне подтверждения
    private final By confirmButton = By.xpath(".//button[text()='Да']");
    // Заголовок модального окна об успешном создании заказа
    private final By orderSuccessModal = By.xpath(".//div[contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstOrderForm(String name, String surname, String address, String metroStation, String phone) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroInput).click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(metroDropdownOption));
        driver.findElement(metroInput).sendKeys(metroStation);
        driver.findElement(metroDropdownOption).click();
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void fillSecondOrderForm(String date, String rentalPeriod, String color, String comment) {
        // Заполнение даты
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(selectedDate).click(); // Клик для скрытия календаря

        // Выбор срока аренды
        driver.findElement(rentalPeriodDropdown).click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(rentalPeriodOption));
        driver.findElements(rentalPeriodOption)
                .stream()
                .filter(element -> element.getText().equals(rentalPeriod))
                .findFirst()
                .get()
                .click();

        // Выбор цвета
        if ("black".equals(color)) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(blackPearlCheckbox));
        } else if ("grey".equals(color)) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(greyHopelessnessCheckbox));
        }

        // Заполнение комментария
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrderButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(orderButton));
        driver.findElement(orderButton).click();
    }

    public void clickConfirmButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmButton))
                .click();
    }

    public boolean isOrderSuccessModalDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessModal))
                .isDisplayed();
    }
}

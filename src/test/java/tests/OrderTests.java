package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import pages.OrderPage;
import utils.WebDriverFactory;
import java.time.Duration;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTests {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    private static Stream<Object[]> orderDataProvider() {
        return Stream.of(
                new Object[]{
                        "Иван",
                        "Петров",
                        "ул. Мира, 1",
                        "Сокольники",
                        "+79991112233",
                        "01.01.2024",
                        "сутки",
                        "black",
                        "Позвонить за час",
                        "header" // Точка входа
                },
                new Object[]{
                        "Мария",
                        "Сидорова",
                        "пр. Вернадского, 100",
                        "Парк культуры",
                        "+79994445566",
                        "15.12.2024",
                        "пятеро суток",
                        "grey",
                        "Нужна запасная батарея",
                        "middle" // Точка входа
                }
        );
    }

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.getWebDriver(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.clickCookieButton();
    }

    @MethodSource("orderDataProvider")
    @ParameterizedTest(name = "Проверка оформления заказа через {9} кнопку для {0} {1}")
    public void testOrderCreation(
            String name,
            String surname,
            String address,
            String metroStation,
            String phone,
            String date,
            String rentalPeriod,
            String color,
            String comment,
            String entryPoint
    ) {
        // Шаг 1: Нажать кнопку «Заказать»
        if ("header".equals(entryPoint)) {
            mainPage.clickOrderHeaderButton();
        } else {
            mainPage.clickOrderMiddleButton();
        }

        // Шаг 2: Заполнить первую часть формы
        orderPage.fillFirstOrderForm(name, surname, address, metroStation, phone);
        orderPage.clickNextButton();

        // Шаг 3: Заполнить вторую часть формы
        orderPage.fillSecondOrderForm(date, rentalPeriod, color, comment);
        orderPage.clickOrderButton();

        // Шаг 4: Подтвердить заказ
        orderPage.clickConfirmButton();

        // Шаг 5: Проверить успешность оформления
        assertTrue(orderPage.isOrderSuccessModalDisplayed(), "Модальное окно об успешном создании заказа не отобразилось");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}

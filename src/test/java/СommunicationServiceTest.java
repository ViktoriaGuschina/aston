import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class СommunicationServiceTest extends BaseTest {

    @DisplayName("Проверка тайтла 'Онлайн пополнение без комиссии'")
    @Test
    public void titleTest() {

        СommunicationService page =
                new СommunicationService(driver);
        String actualTitle = page.getTitle();
        String expectedTitle = "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ";
        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @DisplayName("Проверка видимости логотипов банков")
    @Test
    public void logoVisibleTest() {

        СommunicationService page =
                new СommunicationService(driver);

        Assertions.assertTrue(page.isVisaLogoDisplayed(), "Логотип Visa не отображается");
        Assertions.assertTrue(page.isVerifiedByVisaDisplayed(), "Логотип Verified By Visa не отображается");
        Assertions.assertTrue(page.isMasterCardDisplayed(), "Логотип Mastercard не отображается");
        Assertions.assertTrue(page.isMasterCardSecureCodeDisplayed(), "Логотип Master Card Secure Code не отображается");
        Assertions.assertTrue(page.isBelcartDisplayed(), "Логотип Белкарт не отображается");
    }

    @DisplayName("Клик по ссылке 'Подробнее о сервисе' и проверка тайтла открывшейся страницы")
    @Test
    public void clickOnLinkToLearnMoreAboutServiceTest() {

        СommunicationService page =
                new СommunicationService(driver);

        page.clickLearnMoreAboutServiceButton();
        String actualTitle = page.getTitlePaymentByBankCard();
        String expectedTitle = "Оплата банковской картой";

        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @DisplayName("Заполнение формы услуги связи с проверкой перехода к фрейму, что кнопка гугл пэй видна")
    @Test
    public void fillingOutFormCommunicationServicesCommunicationServicesTest() {

        СommunicationService page = new СommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices("297777777", "100", "test@yandex.ru");
        pagePay.switchingToPaymentIframe()
                .googlePayButtonIsDisable()
                .exitingIframe();
    }

    @DisplayName("Проверка всех плейсхолдеров полей оплаты услуги 'Услуги связи'")
    @Test
    public void checkingPlaceholdersForСommunicationService() {

        СommunicationService page =
                new СommunicationService(driver);
        String expectedPhone = "Номер телефона";
        String expectedAmount = "Сумма";
        String expectedEmail = "E-mail для отправки чека";

        Assertions.assertEquals(expectedPhone, page.getPlaceholderPhoneFieldСommunicationServices());
        Assertions.assertEquals(expectedAmount, page.getPlaceholderAmountFieldСommunicationServices());
        Assertions.assertEquals(expectedEmail, page.getPlaceholderEmailFieldСommunicationServices());
    }
}

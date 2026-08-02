import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Story("Тесты по разделу 'Услуги связи'")
public class CommunicationServiceTest extends BaseTest {

    @Test
    @DisplayName("Проверка тайтла 'Онлайн пополнение без комиссии'")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void titleTest() {

        CommunicationService page =
                new CommunicationService(driver);
        String actualTitle = page.getTitle();
        String expectedTitle = "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ";
        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @Test
    @DisplayName("Проверка видимости логотипов банков")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void logoVisibleTest() {

        CommunicationService page =
                new CommunicationService(driver);

        Assertions.assertTrue(page.isVisaLogoDisplayed(), "Логотип Visa не отображается");
        Assertions.assertTrue(page.isVerifiedByVisaDisplayed(), "Логотип Verified By Visa не отображается");
        Assertions.assertTrue(page.isMasterCardDisplayed(), "Логотип Mastercard не отображается");
        Assertions.assertTrue(page.isMasterCardSecureCodeDisplayed(), "Логотип Master Card Secure Code не отображается");
        Assertions.assertTrue(page.isBelcartDisplayed(), "Логотип Белкарт не отображается");
    }


    @Test
    @DisplayName("Клик по ссылке 'Подробнее о сервисе' и проверка тайтла открывшейся страницы")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void clickOnLinkToLearnMoreAboutServiceTest() {

        CommunicationService page =
                new CommunicationService(driver);

        page.clickLearnMoreAboutServiceButton();
        String actualTitle = page.getTitlePaymentByBankCard();
        String expectedTitle = "Оплата банковской картой";

        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @Test
    @DisplayName("Заполнение формы услуги связи с проверкой перехода к фрейму, что кнопка гугл пэй видна")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void fillingOutFormCommunicationServicesCommunicationServicesTest() {

        CommunicationService page = new CommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices("297777777", "100", "test@yandex.ru");
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 10).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.googlePayButton));
        pagePay.clickGooglePayButton()
                .exitingIframe();
    }


    @Test
    @DisplayName("Проверка всех плейсхолдеров полей оплаты услуги 'Услуги связи'")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void checkingPlaceholdersForСommunicationService() {

        CommunicationService page =
                new CommunicationService(driver);
        String expectedPhone = "Номер телефона";
        String expectedAmount = "Сумма";
        String expectedEmail = "E-mail для отправки чека";

        Assertions.assertEquals(expectedPhone, page.getPlaceholderPhoneFieldСommunicationServices());
        Assertions.assertEquals(expectedAmount, page.getPlaceholderAmountFieldСommunicationServices());
        Assertions.assertEquals(expectedEmail, page.getPlaceholderEmailFieldСommunicationServices());
    }
}

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ServicePaymentWindowTest extends BaseTest {

    String phone = "297777777";
    String amount = "99";
    String email = "test@yandex.ru";

    @Test
    @DisplayName("Заполнение формы услуги связи, с проверкой корректность отображения суммы в окне оплаты")
    public void fillingOutCommunicationServiceFormAndCheckingCorrectDisplayOfAmountInPaymentWindowTest() {

        СommunicationService page =
                new СommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);
        String expectedTextButton = "Оплатить 99.00 BYN";
        String expectedTextCost = "99.00 BYN";

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 5).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));
        Assertions.assertEquals(expectedTextCost, pagePay.getTextCost());
        Assertions.assertEquals(expectedTextButton, pagePay.getTextButtonPay());
        Assertions.assertTrue(pagePay.getTextPhoneLine().contains(phone));
    }


    @Test
    @DisplayName("Заполнение формы услуги связи, проверка плейсхолдеров полей: номер карты, срок действия, cvc, Имя и " +
            "и фамилия; + наличие логотипов карт")
    public void fillingOutCommunicationServiceFormAndCheckingFieldPlaceholdersAndCheckingAvailabilityOfCardLogos() {

        СommunicationService page =
                new СommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        String expectedNumberCard = "Номер карты";
        String expectedValidityPeriod = "Срок действия";
        String expectedCvc = "CVC";
        String expectedName = "Имя и фамилия на карте";

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 5).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));

        Assertions.assertEquals(expectedNumberCard, pagePay.getPlaceholderNumberCardField());
        Assertions.assertEquals(expectedValidityPeriod, pagePay.getPlaceholderValidityPeriodField());
        Assertions.assertEquals(expectedCvc, pagePay.getPlaceholderCvcField());
        Assertions.assertEquals(expectedName, pagePay.getPlaceholderNameField());
    }

    @Test
    @DisplayName("Заполнение формы услуги связи и проверка видимости логотипов карт")
    public void testCardLogosVisibility() {
        СommunicationService page = new СommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 5).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));

        Assertions.assertTrue(pagePay.areAllCardLogosVisible());
    }
}



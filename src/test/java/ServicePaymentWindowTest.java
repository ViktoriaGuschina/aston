import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Story("Тесты окна оплаты")
public class ServicePaymentWindowTest extends BaseTest {

    @ParameterizedTest(name = "Тест с данными: phone={0}, amount={1}, email={2}")
    @CsvSource({
            "297777777, 99, test@yandex.ru",
    })
    @DisplayName("Заполнение формы услуги связи, с проверкой корректности отображения данных в окне оплаты")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Тест проверяет, что при заполнении формы услуги связи в окне оплаты корректно отображаются: сумма, номер телефона и текст кнопки")
    public void fillingOutCommunicationServiceFormAndCheckingCorrectDisplayOfAmountInPaymentWindowTest(String phone,
                                                                                                       String amount,
                                                                                                       String email) {

        CommunicationService page =
                new CommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 15).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));

        Allure.step(String.format("Проверка отображения суммы в окне оплаты: ожидается %s", String.format("%s.00 BYN", amount)), () -> {
            String expectedTextCost = String.format("%s.00 BYN", amount);
            String actualTextCost = pagePay.getTextCost();
            Assertions.assertEquals(expectedTextCost, actualTextCost,
                    "Стоимость в окне оплаты не соответствует ожидаемой");
        });
        Allure.step(String.format("Проверка текста кнопки оплаты: ожидается 'Оплатить %s.00 BYN'", amount), () -> {
            String expectedTextButton = String.format("Оплатить %s.00 BYN", amount);
            String actualTextButton = pagePay.getTextButtonPay();
            Assertions.assertEquals(expectedTextButton, actualTextButton,
                    "Текст кнопки не соответствует ожидаемому");
        });

        Allure.step(String.format("Проверка отображения номера телефона: ожидается %s", phone), () -> {
            String actualPhoneLine = pagePay.getTextPhoneLine();
            Assertions.assertTrue(actualPhoneLine.contains(phone),
                    "Номер телефона не отображается в окне оплаты");
        });
    }


    @ParameterizedTest(name = "Тест с данными: phone={0}, amount={1}, email={2}")
    @CsvSource({
            "297777777, 99, test@yandex.ru",
    })
    @DisplayName("Заполнение формы услуги связи, проверка плейсхолдеров полей: номер карты, срок действия, cvc, Имя и " +
            "и фамилия; + наличие логотипов карт")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void fillingOutCommunicationServiceFormAndCheckingFieldPlaceholdersAndCheckingAvailabilityOfCardLogos(String phone,
                                                                                                                 String amount,
                                                                                                                 String email) {
        CommunicationService page =
                new CommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 15).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));

        Allure.step("Проверка плейсхолдера поля 'Номер карты': ожидается 'Номер карты'", () -> {
            String expectedNumberCard = "Номер карты";
            String actualNumberCard = pagePay.getPlaceholderNumberCardField();
            Assertions.assertEquals(expectedNumberCard, actualNumberCard,
                    "Плейсхолдер поля 'Номер карты' не соответствует ожидаемому");
        });

        Allure.step("Проверка плэйсхолера поля 'Срок действия': ожидается 'Срок действия'", () -> {
            String expectedValidityPeriod = "Срок действия";
            String actualValidityPeriod = pagePay.getPlaceholderValidityPeriodField();
            Assertions.assertEquals(expectedValidityPeriod, actualValidityPeriod);
        });

        Allure.step("Проверка плэйсхолера поля 'CVC': ожидается 'CVC'", () -> {
            String expectedCvc = "CVC";
            String actualCvc = pagePay.getPlaceholderCvcField();
            Assertions.assertEquals(expectedCvc, actualCvc);
        });

        Allure.step("Проверка плэйсхолера поля 'Имя и фамилия на карте': ожидается 'Имя и фамилия на карте'", () -> {
            String expectedName = "Имя и фамилия на карте";
            String actualName = pagePay.getPlaceholderNameField();
            Assertions.assertEquals(expectedName, actualName);
        });
    }

    @ParameterizedTest(name = "Тест с данными: phone={0}, amount={1}, email={2}")
    @CsvSource({
            "297777777, 99, test@yandex.ru",
    })
    @DisplayName("Заполнение формы услуги связи и проверка видимости логотипов карт")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void testCardLogosVisibility(String phone, String amount, String email) {

        CommunicationService page = new CommunicationService(driver);
        ServicePaymentWindow pagePay = new ServicePaymentWindow(driver);

        page.fillingOutFormCommunicationServices(phone, amount, email);
        pagePay.switchingToPaymentIframe();
        new WebDriverWait(driver, 10).until(ExpectedConditions.visibilityOfElementLocated(ServicePaymentWindow.cost));

        Assertions.assertTrue(pagePay.areAllCardLogosVisible());
    }
}



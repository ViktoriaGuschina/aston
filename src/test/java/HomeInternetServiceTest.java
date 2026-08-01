
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class HomeInternetServiceTest extends BaseTest {

    @DisplayName("Проверка всех плейсхолдеров полей оплаты услуги 'Домашний интернет'")
    @Test
    public void checkingPlaceholdersForHomeInternetService() {

        HomeInternetService page =
                new HomeInternetService(driver);
        String expectedPhone = "Номер абонента";
        String expectedAmount = "Сумма";
        String expectedEmail = "E-mail для отправки чека";

        page.choosingHomeInternetService();
        Assertions.assertEquals(expectedPhone, page.getPlaceholderPhoneFieldHomeInternetServices());
        Assertions.assertEquals(expectedAmount, page.getPlaceholderAmountFieldHomeInternetServices());
        Assertions.assertEquals(expectedEmail, page.getPlaceholderEmailFieldHomeInternetServices());
    }
}

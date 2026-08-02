
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Story("Тесты по разделу 'Домашний интернет'")
public class HomeInternetServiceTest extends BaseTest {

    @Test
    @DisplayName("Проверка всех плейсхолдеров полей")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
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

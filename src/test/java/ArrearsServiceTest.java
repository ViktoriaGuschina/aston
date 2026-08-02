import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Story("Тесты по разделу 'Задолженность'")
public class ArrearsServiceTest extends BaseTest{

    @Test
    @DisplayName("Проверка всех плейсхолдеров полей")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
    public void checkingPlaceholdersForArrearsService() {

        ArrearsService page =
                new ArrearsService(driver);

        String expectedAccountNumber = "Номер счета на 2073";
        String expectedAmount = "Сумма";
        String expectedEmail = "E-mail для отправки чека";

        page.choosingArrearsService();
        Assertions.assertEquals(expectedAccountNumber, page.getPlaceholderAccountNumberFieldArrearsServices());
        Assertions.assertEquals(expectedAmount, page.getPlaceholderAmountFieldArrearsServices());
        Assertions.assertEquals(expectedEmail, page.getPlaceholderEmailFieldArrearsServices());
    }
}

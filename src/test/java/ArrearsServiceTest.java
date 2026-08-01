import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ArrearsServiceTest extends BaseTest{

    @DisplayName("Проверка всех плейсхолдеров полей оплаты услуги 'Задолженность'")
    @Test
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

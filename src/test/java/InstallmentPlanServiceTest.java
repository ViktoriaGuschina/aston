import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InstallmentPlanServiceTest extends BaseTest{

    @DisplayName("Проверка всех плейсхолдеров полей оплаты услуги 'Рассрочка'")
    @Test
    public void checkingPlaceholdersForInstallmentPlanService() {

        InstallmentPlanService page =
                new InstallmentPlanService(driver);

        String expectedPhone = "Номер счета на 44";
        String expectedAmount = "Сумма";
        String expectedEmail = "E-mail для отправки чека";

        page.choosingInstallmentPlanService();
        Assertions.assertEquals(expectedPhone, page.getPlaceholderPhoneFieldInstallmentPlanServices());
        Assertions.assertEquals(expectedAmount, page.getPlaceholderAmountFieldInstallmentPlanServices());
        Assertions.assertEquals(expectedEmail, page.getPlaceholderEmailFieldInstallmentPlanServices());
    }
}

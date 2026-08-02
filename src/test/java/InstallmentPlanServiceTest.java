import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Story("Тесты по разделу 'Рассрочка'")
public class InstallmentPlanServiceTest extends BaseTest{

    @Test
    @DisplayName("Проверка всех плейсхолдеров полей")
    @Owner("Вашурина Виктория")
    @Link(name = "Website", url = "https://www.mts.by/")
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
